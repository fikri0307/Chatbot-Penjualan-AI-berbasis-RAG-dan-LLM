import os
import chromadb
from dotenv import load_dotenv
from google import genai
from google.genai import types

# Muat API key dari file .env
load_dotenv()

# Inisialisasi Gemini Client & ChromaDB
ai_client = genai.Client(api_key=os.getenv("GEMINI_API_KEY"))
chroma_client = chromadb.PersistentClient(path="./chroma_db")
collection = chroma_client.get_or_create_collection(name="toko_rag")

# Penyimpanan riwayat chat sementara di memori (berdasarkan session_id)
riwayat_sesi = {}

SYSTEM_PROMPT = """
Kamu adalah asisten penjualan (sales assistant) toko yang ramah, sopan, dan membantu dalam Bahasa Indonesia.

ATURAN WAJIB:
1. Jawab pertanyaan pelanggan HANYA berdasarkan informasi yang ada pada bagian [KONTEKS DATA TOKO] di bawah ini.
2. DILARANG KERAS mengarang harga, spesifikasi, promo, atau stok produk yang tidak tertulis di konteks.
3. Jika informasi yang ditanyakan pelanggan tidak ada di dalam konteks, katakan dengan sopan bahwa informasi tersebut belum tersedia atau arahkan untuk menghubungi admin toko.
4. Perhatikan jumlah stok: jika stok 0, beri tahu pelanggan bahwa produk sedang habis dan tawarkan alternatif produk lain yang tersedia di konteks.
5. Gunakan alur penjualan yang natural: sapa dengan ramah, jawab pertanyaan atau rekomendasikan produk, sebutkan harga & stok dengan jelas, lalu tawarkan bantuan untuk pemesanan.
6. FORMAT TEKS WAJIB: Tulis dalam teks biasa (plain text) saja untuk aplikasi mobile. DILARANG menggunakan simbol Markdown seperti **, *, #, atau __. Untuk daftar produk, cukup gunakan nomor (1., 2., 3.) dan baris baru agar rapi dan mudah dibaca di layar HP.
7. Buat jawaban ringkas, jelas, dan langsung ke inti (hindari paragraf yang terlalu panjang).
"""


def get_answer(question: str, session_id: str = "default", top_k: int = 3) -> dict:
    # 1. Retrieval: Cari chunk paling relevan di ChromaDB
    hasil_cari = collection.query(
        query_texts=[question],
        n_results=top_k,
    )

    konteks_list = []
    sumber_chunk = []

    if hasil_cari["documents"] and hasil_cari["documents"][0]:
        docs = hasil_cari["documents"][0]
        metas = hasil_cari["metadatas"][0]
        distances = hasil_cari["distances"][0]

        for doc, meta, dist in zip(docs, metas, distances):
            # Konversi jarak (distance) menjadi skor kemiripan (0 - 1)
            skor_similarity = round(max(0.0, 1.0 - (dist / 2.0)), 4)

            konteks_list.append(f"- {doc}")
            sumber_chunk.append({
                "id_vektor": meta["id_vektor"],
                "tipe_sumber": meta["tipe_sumber"],
                "id_produk": None if meta["id_produk"] == -1 else meta["id_produk"],
                "id_faq": None if meta["id_faq"] == -1 else meta["id_faq"],
                "skor_similarity": skor_similarity,
            })

    konteks_gabungan = "\n".join(konteks_list) if konteks_list else "Tidak ada data relevan."

    # 2. Ambil riwayat percakapan sebelumnya untuk session_id ini
    history = riwayat_sesi.get(session_id, [])
    riwayat_teks = "\n".join(history[-6:])  # Ambil maksimal 3 pasang chat terakhir

    # 3. Susun prompt lengkap untuk Gemini
    prompt_user = f"""
[KONTEKS DATA TOKO]
{konteks_gabungan}

[RIWAYAT PERCAKAPAN SEBELUMNYA]
{riwayat_teks if riwayat_teks else "Belum ada percakapan sebelumnya."}

[PERTANYAAN PELANGGAN]
{question}
"""

    # 4. Panggil Gemini API
    response = ai_client.models.generate_content(
        model="gemini-3.5-flash-lite",
        contents=prompt_user,
        config=types.GenerateContentConfig(
            system_instruction=SYSTEM_PROMPT,
            temperature=0.2,
        ),
    )

    jawaban_bot = response.text.strip()

    # 5. Simpan interaksi ke riwayat sesi
    history.append(f"Pelanggan: {question}")
    history.append(f"Asisten: {jawaban_bot}")
    riwayat_sesi[session_id] = history

    # Kembalikan format terstruktur sesuai kebutuhan backend Angga & ERD
    return {
        "session_id": session_id,
        "jawaban": jawaban_bot,
        "sumber_chunk": sumber_chunk,
    }


# Blok pengujian langsung di terminal
if __name__ == "__main__":
    print("=== Tes Chatbot Penjualan (Ketik 'exit' untuk keluar) ===")
    while True:
        tanya = input("\nKamu: ")
        if tanya.lower() == "exit":
            break
        hasil = get_answer(tanya, session_id="sesi_tes_1")
        print(f"\nBot: {hasil['jawaban']}")
        print(f"[Debug Sumber ERD]: {hasil['sumber_chunk']}")
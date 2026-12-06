# Dokumentasi Pipeline RAG & Konfigurasi LLM

## 1. Spesifikasi Model & Vector Database
* **LLM:** `gemini-3.5-flash-lite` (Google Gemini API - Free Tier: 15 RPM / 500 RPD)
* **Temperature:** `0.2` (diatur rendah agar jawaban konsisten dan meminimalkan halusinasi)
* **Vector Database:** ChromaDB (lokal persisten di folder `./chroma_db`)
* **Model Embedding:** `all-MiniLM-L6-v2` (default ChromaDB ONNX)

## 2. Parameter Retrieval & Chunking
* **Metode Chunking:** Per entitas baris data (1 baris produk = 1 chunk; 1 item FAQ = 1 chunk) agar konteks harga, stok, dan deskripsi tidak terpotong.
* **Top-K Retrieval:** `3` dokumen teratas berdasarkan *similarity search*.
* **Memori Percakapan:** Menyimpan maksimal 6 pesan terakhir (3 pasang tanya-jawab) per `session_id`.

## 3. Cara Penggunaan Modul untuk Backend (Angga)
1. Jalankan `python rag/ingest.py` setiap kali ada pembaruan pada `data/katalog_produk.csv` atau `data/faq.json`.
2. Panggil fungsi utama di endpoint chat:
   ```python
   from rag.chatbot import get_answer

   hasil = get_answer(question="Halo, ada kopi arabika?", session_id="sesi_1")
   # Output berupa dictionary:
   # {
   #   "session_id": "sesi_1",
   #   "jawaban": "...",
   #   "sumber_chunk": [{"id_vektor": "...", "tipe_sumber": "...", "id_produk": 1, "id_faq": None, "skor_similarity": 0.6085}]
   # }

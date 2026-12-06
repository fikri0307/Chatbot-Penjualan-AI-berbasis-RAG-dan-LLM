import json
import os
import chromadb
import pandas as pd


def jalankan_ingest():
    client = chromadb.PersistentClient(path="./chroma_db")

    try:
        client.delete_collection(name="toko_rag")
    except Exception:
        pass

    collection = client.create_collection(name="toko_rag")

    dokumen_teks = []
    metadata_list = []
    id_vektor_list = []

    # 1. Baca katalog_produk.csv
    if os.path.exists("data/katalog_produk.csv"):
        df_produk = pd.read_csv("data/katalog_produk.csv")
        for _, row in df_produk.iterrows():
            id_produk = int(row["id_produk"])
            teks = (
                f"Produk: {row['nama']}. "
                f"Harga: Rp{int(row['harga']):,}. "
                f"Stok tersedia: {row['stok']} unit. "
                f"Deskripsi: {row['deskripsi']}"
            )
            id_vektor = f"produk_{id_produk}_chunk_1"

            dokumen_teks.append(teks)
            id_vektor_list.append(id_vektor)
            metadata_list.append({
                "tipe_sumber": "produk",
                "id_produk": id_produk,
                "id_faq": -1,
                "id_vektor": id_vektor,
            })

    # 2. Baca faq.json
    if os.path.exists("data/faq.json"):
        with open("data/faq.json", "r", encoding="utf-8") as f:
            data_faq = json.load(f)

        for item in data_faq:
            id_faq = int(item["id_faq"])
            teks = (
                f"Topik FAQ: {item['topik']}. "
                f"Pertanyaan: {item['pertanyaan']} "
                f"Jawaban: {item['jawaban']}"
            )
            id_vektor = f"faq_{id_faq}_chunk_1"

            dokumen_teks.append(teks)
            id_vektor_list.append(id_vektor)
            metadata_list.append({
                "tipe_sumber": "faq",
                "id_produk": -1,
                "id_faq": id_faq,
                "id_vektor": id_vektor,
            })

    if dokumen_teks:
        collection.add(
            documents=dokumen_teks,
            metadatas=metadata_list,
            ids=id_vektor_list,
        )
        print(f"Sukses! Berhasil menyimpan {len(dokumen_teks)} chunk ke folder chroma_db.")
    else:
        print("Data kosong atau file tidak ditemukan.")


if __name__ == "__main__":
    jalankan_ingest()
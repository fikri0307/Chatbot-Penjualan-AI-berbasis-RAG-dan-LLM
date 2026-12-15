export type ScreenId =
  | 'home'
  | 'product-detail'
  | 'chatbot'
  | 'chat-history'
  | 'cart'
  | 'orders'
  | 'profile';

export type PastelTone = 'mint' | 'peach' | 'lavender' | 'yellow' | 'sky';

export interface Kategori {
  id: string;
  nama: string;
  pastel: PastelTone;
  iconKey: 'all' | 'audio' | 'skincare' | 'home' | 'desk';
}

export interface Produk {
  id: string;
  kategoriId: string;
  kategoriNama: string;
  nama: string;
  harga: number;
  hargaCoret?: number;
  stok: number;
  terjual: number;
  rating: number;
  badge?: 'Terlaris' | 'Promo';
  gambar: string;
  deskripsi: string;
  keunggulan: string[];
  garansi: string;
}

export interface SumberRAG {
  dokumenId: string;
  judulSumber: string;
  tipeSumber: 'Deskripsi Produk' | 'FAQ Toko' | 'Kebijakan Pesanan';
  kutipan: string;
  skorKemiripan: number; // 0.00 - 1.00
}

export interface PesanChat {
  id: string;
  pengirim: 'user' | 'bot';
  teks: string;
  waktu: string;
  produkId?: string;
  sumberRag?: SumberRAG;
  feedback?: 'up' | 'down' | null;
}

export interface Percakapan {
  id: string;
  judul: string;
  tanggal: string;
  waktuTerakhir: string;
  status: 'Berlangsung' | 'Selesai';
  pesan: PesanChat[];
}

export interface CartItem {
  produkId: string;
  qty: number;
  viaChatbot?: boolean;
}

export interface DetailPesananItem {
  produkId: string;
  namaProduk: string;
  gambar: string;
  hargaSatuan: number;
  qty: number;
  subtotal: number;
}

export type StatusPesanan = 'Diproses' | 'Dikirim' | 'Selesai';

export interface TimelineStep {
  judul: string;
  waktu: string;
  keterangan: string;
  selesai: boolean;
  aktif?: boolean;
}

export interface Pesanan {
  id: string;
  tanggal: string;
  status: StatusPesanan;
  dibuatLewatChatbot: boolean;
  metodePembayaran: string;
  kurir: string;
  alamat: string;
  ongkir: number;
  diskon: number;
  total: number;
  items: DetailPesananItem[];
  timeline: TimelineStep[];
}

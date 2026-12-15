import { Kategori, Percakapan, Pesanan, Produk, SumberRAG } from '../types/app';

export const formatRupiah = (nominal: number): string => {
  return 'Rp ' + nominal.toLocaleString('id-ID');
};

export const KATEGORI_LIST: Kategori[] = [
  { id: 'semua', nama: 'Semua', pastel: 'sky', iconKey: 'all' },
  { id: 'elektronik', nama: 'Elektronik', pastel: 'mint', iconKey: 'audio' },
  { id: 'skincare', nama: 'Skincare', pastel: 'peach', iconKey: 'skincare' },
  { id: 'gaya-hidup', nama: 'Gaya Hidup', pastel: 'lavender', iconKey: 'home' },
  { id: 'aksesoris', nama: 'Aksesoris', pastel: 'yellow', iconKey: 'desk' },
];

export const PRODUK_LIST: Produk[] = [
  {
    id: 'PRD-001',
    kategoriId: 'elektronik',
    kategoriNama: 'Elektronik',
    nama: 'AeroBuds Pro ANC Wireless',
    harga: 429000,
    hargaCoret: 549000,
    stok: 24,
    terjual: 418,
    rating: 4.9,
    badge: 'Terlaris',
    gambar:
      'https://images.unsplash.com/photo-1738920424218-3d28b951740a?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxtaW5pbWFsaXN0JTIwd2lyZWxlc3MlMjBoZWFkcGhvbmVzJTIwd2hpdGUlMjBiYWNrZ3JvdW5kfGVufDF8fHx8MTc5NDk5OTM1OXww&ixlib=rb-4.1.0&q=80&w=1080',
    deskripsi:
      'Earbuds nirkabel generasi terbaru dengan peredam bising aktif (Hybrid ANC 42dB), baterai tahan hingga 32 jam bersama casing pengisi daya USB-C, serta mikrofon jernih untuk rapat online maupun olahraga.',
    keunggulan: ['Hybrid ANC 42dB', 'Baterai 32 Jam', 'Tahan Air IPX5', 'Bluetooth 5.4'],
    garansi: 'Garansi Resmi 12 Bulan Tukar Baru',
  },
  {
    id: 'PRD-002',
    kategoriId: 'skincare',
    kategoriNama: 'Skincare',
    nama: 'LumiGlow Hydra Barrier Serum',
    harga: 159000,
    hargaCoret: 189000,
    stok: 38,
    terjual: 612,
    rating: 4.9,
    badge: 'Promo',
    gambar:
      'https://images.unsplash.com/photo-1739980213756-753aea153bb8?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxtaW5pbWFsaXN0JTIwc2tpbmNhcmUlMjBzZXJ1bSUyMGJvdHRsZSUyMHBhc3RlbHxlbnwxfHx8fDE3OTQ5OTkzNTl8MA&ixlib=rb-4.1.0&q=80&w=1080',
    deskripsi:
      'Serum wajah bertekstur ringan dengan 5X Ceramide, Niacinamide 5%, dan Hyaluronic Acid untuk memperkuat skin barrier, melembapkan 24 jam, dan mencerahkan kulit kusam. Aman untuk kulit sensitif & terdaftar BPOM.',
    keunggulan: ['5X Ceramide + HA', 'Aman Kulit Sensitif', 'BPOM & Halal', 'Tanpa Alkohol'],
    garansi: 'Jaminan Produk Original 100% BPOM',
  },
  {
    id: 'PRD-003',
    kategoriId: 'gaya-hidup',
    kategoriNama: 'Gaya Hidup',
    nama: 'NordicSip Vacuum Tumbler 600ml',
    harga: 185000,
    stok: 15,
    terjual: 295,
    rating: 4.8,
    badge: 'Terlaris',
    gambar:
      'https://images.unsplash.com/photo-1642698043660-a3827ca09337?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxtb2Rlcm4lMjBpbnN1bGF0ZWQlMjB0dW1ibGVyJTIwY29mZmVlJTIwbXVnJTIwc3R1ZGlvfGVufDF8fHx8MTc5NDk5OTM2MHww&ixlib=rb-4.1.0&q=80&w=1080',
    deskripsi:
      'Tumbler insulasi vakum dinding ganda berbahan Stainless Steel SUS 316 food-grade. Menjaga minuman dingin hingga 18 jam dan hangat hingga 12 jam dengan tutup anti bocor.',
    keunggulan: ['Dingin 18 Jam', 'Stainless SUS 316', 'Anti Bocor 360°', 'Bebas BPA'],
    garansi: 'Garansi Insulasi Termal 6 Bulan',
  },
  {
    id: 'PRD-004',
    kategoriId: 'aksesoris',
    kategoriNama: 'Aksesoris',
    nama: 'ChronoFit Watch S3 AMOLED',
    harga: 649000,
    hargaCoret: 799000,
    stok: 9,
    terjual: 184,
    rating: 4.8,
    badge: 'Promo',
    gambar:
      'https://images.unsplash.com/photo-1638095562082-449d8c5a47b4?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxhcHBsZSUyMHdhdGNoJTIwc21hcnR3YXRjaCUyMG1pbmltYWxpc3QlMjBzdHVkaW98ZW58MXx8fHwxNzk0OTk5MzgyfDA&ixlib=rb-4.1.0&q=80&w=1080',
    deskripsi:
      'Smartwatch ramping dengan layar AMOLED 1.85 inci jernih, pemantau detak jantung & SpO2 24 jam, lebih dari 100 mode olahraga, notifikasi WhatsApp, serta ketahanan baterai hingga 10 hari.',
    keunggulan: ['Layar AMOLED 60Hz', 'Baterai 10 Hari', 'Sensor SpO2 & Tidur', 'Tahan Air 5ATM'],
    garansi: 'Garansi Resmi 12 Bulan',
  },
  {
    id: 'PRD-005',
    kategoriId: 'aksesoris',
    kategoriNama: 'Aksesoris',
    nama: 'KeyFlow Compact Wireless Mech',
    harga: 525000,
    stok: 12,
    terjual: 143,
    rating: 4.9,
    badge: 'Terlaris',
    gambar:
      'https://images.unsplash.com/photo-1616175304583-ed54838016f3?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwyfHxtaW5pbWFsaXN0JTIwc21hcnR3YXRjaCUyMGRlc2slMjBsYW1wJTIwbWVjaGFuaWNhbCUyMGtleWJvYXJkfGVufDF8fHx8MTc5NDk5OTM2MHww&ixlib=rb-4.1.0&q=80&w=1080',
    deskripsi:
      'Keyboard mekanikal wireless 75% dengan tactile silent switch yang empuk dan hening di ruang kerja. Mendukung koneksi multi-device hingga 3 perangkat (Mac, Windows, iPad).',
    keunggulan: ['Multi-Device 3 Slot', 'Silent Tactile Switch', 'Hot-Swappable', 'USB-C & BT 5.1'],
    garansi: 'Garansi Resmi 1 Tahun',
  },
  {
    id: 'PRD-006',
    kategoriId: 'skincare',
    kategoriNama: 'Skincare',
    nama: 'Botanica Calm Mist & Toner Set',
    harga: 210000,
    hargaCoret: 245000,
    stok: 19,
    terjual: 227,
    rating: 4.7,
    badge: 'Promo',
    gambar:
      'https://images.unsplash.com/photo-1739980129988-a7529a82a34f?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHw0fHxtaW5pbWFsaXN0JTIwc2tpbmNhcmUlMjBzZXJ1bSUyMGJvdHRsZSUyMHBhc3RlbHxlbnwxfHx8fDE3OTQ5OTkzNTl8MA&ixlib=rb-4.1.0&q=80&w=1080',
    deskripsi:
      'Paket face mist & hydrating toner ekstrak Centella Asiatica dan Chamomile untuk menenangkan kemerahan serta menyegarkan wajah sepanjang hari.',
    keunggulan: ['Centella Asiatica', 'pH Seimbang 5.5', 'Menenangkan Kulit', 'Isi 2 Botol'],
    garansi: 'Jaminan Produk Original 100% BPOM',
  },
];

export const FAQ_RAG_CHUNKS: Record<string, SumberRAG> = {
  caraPemesanan: {
    dokumenId: 'FAQ-ORD-01',
    judulSumber: 'FAQ Cara Pemesanan & Pembayaran',
    tipeSumber: 'FAQ Toko',
    kutipan:
      'Pelanggan dapat memesan langsung melalui tombol "Pesan" di chat asisten AI atau menekan "+ Keranjang" pada katalog produk, lalu konfirmasi alamat dan klik "Buat Pesanan". Tersedia QRIS, Virtual Account, & Gratis Ongkir.',
    skorKemiripan: 0.96,
  },
  statusPesanan: {
    dokumenId: 'POL-SHP-04',
    judulSumber: 'Kebijakan Pelacakan & Pengiriman Pesanan',
    tipeSumber: 'Kebijakan Pesanan',
    kutipan:
      'Setiap pesanan yang terverifikasi sebelum pukul 16.00 WIB diproses & dikirim di hari yang sama. Pelanggan dapat memantau timeline pengiriman real-time pada menu Pesanan.',
    skorKemiripan: 0.92,
  },
  cekStokUmum: {
    dokumenId: 'DB-KATALOG-LIVE',
    judulSumber: 'Tabel Produk & Inventaris Real-Time',
    tipeSumber: 'Deskripsi Produk',
    kutipan:
      'Sinkronisasi stok gudang aktif: AeroBuds Pro ANC (24 unit), LumiGlow Hydra Serum (38 unit), NordicSip Tumbler (15 unit), ChronoFit Watch S3 (9 unit). Semua siap kirim hari ini.',
    skorKemiripan: 0.95,
  },
};

export const INITIAL_PERCAKAPAN: Percakapan[] = [
  {
    id: 'PRC-2025-019',
    judul: 'Rekomendasi earbuds ANC & cek stok',
    tanggal: 'Hari ini, 10:14',
    waktuTerakhir: '10:16',
    status: 'Berlangsung',
    pesan: [
      {
        id: 'msg-1',
        pengirim: 'bot',
        teks: 'Halo Nadia! Saya asisten belanja AI yang terhubung langsung ke katalog produk & FAQ toko. Ada produk yang sedang kamu cari hari ini?',
        waktu: '10:14',
        feedback: null,
      },
      {
        id: 'msg-2',
        pengirim: 'user',
        teks: 'Aku butuh rekomendasi earbuds wireless yang ada peredam bising buat meeting online, budget di bawah 500 ribu.',
        waktu: '10:15',
      },
      {
        id: 'msg-3',
        pengirim: 'bot',
        teks: 'Untuk kebutuhan meeting online di bawah Rp 500.000, saya sangat merekomendasikan AeroBuds Pro ANC Wireless. Dilengkapi Hybrid ANC 42dB untuk meredam suara sekitar, mikrofon jernih, dan baterai awet 32 jam. Saat ini sedang promo dan stoknya tersedia 24 unit!',
        waktu: '10:16',
        produkId: 'PRD-001',
        sumberRag: {
          dokumenId: 'PRD-001-DESC',
          judulSumber: 'Deskripsi Produk: AeroBuds Pro ANC Wireless',
          tipeSumber: 'Deskripsi Produk',
          kutipan:
            'Earbuds nirkabel dengan peredam bising aktif (Hybrid ANC 42dB), baterai tahan hingga 32 jam, mikrofon jernih untuk rapat online. Harga Rp 429.000 (Stok: 24).',
          skorKemiripan: 0.94,
        },
        feedback: 'up',
      },
    ],
  },
  {
    id: 'PRC-2025-014',
    judul: 'Konsultasi serum untuk kulit sensitif',
    tanggal: '15 Mei 2025',
    waktuTerakhir: '19:42',
    status: 'Selesai',
    pesan: [
      {
        id: 'msg-h1',
        pengirim: 'user',
        teks: 'Apakah LumiGlow Serum aman dipakai untuk kulit sensitif dan kemerahan?',
        waktu: '19:40',
      },
      {
        id: 'msg-h2',
        pengirim: 'bot',
        teks: 'Ya, sangat aman! LumiGlow Hydra Barrier Serum diformulasikan tanpa alkohol dengan kandungan 5X Ceramide dan Hyaluronic Acid yang menenangkan kemerahan serta memperkuat skin barrier. Sudah terdaftar resmi BPOM.',
        waktu: '19:42',
        produkId: 'PRD-002',
        sumberRag: {
          dokumenId: 'PRD-002-DESC',
          judulSumber: 'Deskripsi Produk: LumiGlow Hydra Barrier Serum',
          tipeSumber: 'Deskripsi Produk',
          kutipan:
            'Serum wajah bertekstur ringan dengan 5X Ceramide, Niacinamide 5%, dan Hyaluronic Acid... Aman untuk kulit sensitif, tanpa alkohol & terdaftar BPOM.',
          skorKemiripan: 0.97,
        },
        feedback: 'up',
      },
    ],
  },
  {
    id: 'PRC-2025-008',
    judul: 'Tanya garansi & pengiriman instan Jakarta',
    tanggal: '10 Mei 2025',
    waktuTerakhir: '14:08',
    status: 'Selesai',
    pesan: [
      {
        id: 'msg-g1',
        pengirim: 'user',
        teks: 'Kalau pesan sekarang apakah bisa dikirim hari ini ke Jakarta Selatan?',
        waktu: '14:07',
      },
      {
        id: 'msg-g2',
        pengirim: 'bot',
        teks: 'Bisa banget, Nadia! Pesanan yang dikonfirmasi sebelum pukul 16.00 WIB langsung dikemas dan dikirim di hari yang sama, termasuk layanan Reguler Gratis Ongkir maupun Kurir Instan.',
        waktu: '14:08',
        sumberRag: FAQ_RAG_CHUNKS.statusPesanan,
        feedback: null,
      },
    ],
  },
];

export const INITIAL_PESANAN: Pesanan[] = [
  {
    id: 'ORD-20250516-712',
    tanggal: '16 Mei 2025, 14:20',
    status: 'Dikirim',
    dibuatLewatChatbot: true,
    metodePembayaran: 'QRIS Instan',
    kurir: 'SapaExpress Reguler (Gratis Ongkir)',
    alamat: 'Nadia Putri · Jl. Kemang Raya No. 42, Bangka, Mampang Prapatan, Jakarta Selatan 12730',
    ongkir: 0,
    diskon: 20000,
    total: 568000,
    items: [
      {
        produkId: 'PRD-001',
        namaProduk: 'AeroBuds Pro ANC Wireless',
        gambar: PRODUK_LIST[0].gambar,
        hargaSatuan: 429000,
        qty: 1,
        subtotal: 429000,
      },
      {
        produkId: 'PRD-002',
        namaProduk: 'LumiGlow Hydra Barrier Serum',
        gambar: PRODUK_LIST[1].gambar,
        hargaSatuan: 159000,
        qty: 1,
        subtotal: 159000,
      },
    ],
    timeline: [
      {
        judul: 'Pesanan Dibuat lewat Chatbot AI',
        waktu: '16 Mei, 14:20',
        keterangan: 'Pesanan berhasil dibuat melalui rekomendasi asisten AI.',
        selesai: true,
      },
      {
        judul: 'Pembayaran Terverifikasi',
        waktu: '16 Mei, 14:21',
        keterangan: 'Pembayaran via QRIS Instan telah diterima otomatis.',
        selesai: true,
      },
      {
        judul: 'Sedang Dikirim Kurir',
        waktu: '17 Mei, 09:15',
        keterangan: 'Paket sedang dibawa kurir menuju Jakarta Selatan (Resi: SPX-8829140).',
        selesai: true,
        aktif: true,
      },
      {
        judul: 'Pesanan Selesai',
        waktu: 'Estimasi hari ini',
        keterangan: 'Menunggu konfirmasi penerimaan paket di alamat tujuan.',
        selesai: false,
      },
    ],
  },
  {
    id: 'ORD-20250515-604',
    tanggal: '15 Mei 2025, 19:50',
    status: 'Diproses',
    dibuatLewatChatbot: false,
    metodePembayaran: 'BCA Virtual Account',
    kurir: 'SapaExpress Reguler (Gratis Ongkir)',
    alamat: 'Nadia Putri · Jl. Kemang Raya No. 42, Bangka, Mampang Prapatan, Jakarta Selatan 12730',
    ongkir: 0,
    diskon: 0,
    total: 185000,
    items: [
      {
        produkId: 'PRD-003',
        namaProduk: 'NordicSip Vacuum Tumbler 600ml',
        gambar: PRODUK_LIST[2].gambar,
        hargaSatuan: 185000,
        qty: 1,
        subtotal: 185000,
      },
    ],
    timeline: [
      {
        judul: 'Pesanan Dibuat',
        waktu: '15 Mei, 19:50',
        keterangan: 'Pesanan diterima sistem.',
        selesai: true,
      },
      {
        judul: 'Sedang Dikemas Gudang',
        waktu: '16 Mei, 08:30',
        keterangan: 'Tim gudang sedang memeriksa kualitas produk & mengemas pesanan.',
        selesai: true,
        aktif: true,
      },
      {
        judul: 'Diserahkan ke Kurir',
        waktu: 'Menunggu penjemputan',
        keterangan: 'Paket siap dijemput mitra logistik.',
        selesai: false,
      },
      {
        judul: 'Pesanan Selesai',
        waktu: '-',
        keterangan: 'Pesanan tiba di alamat tujuan.',
        selesai: false,
      },
    ],
  },
  {
    id: 'ORD-20250504-391',
    tanggal: '04 Mei 2025, 11:05',
    status: 'Selesai',
    dibuatLewatChatbot: true,
    metodePembayaran: 'QRIS Instan',
    kurir: 'Kurir Instan 3 Jam',
    alamat: 'Nadia Putri · Jl. Kemang Raya No. 42, Bangka, Mampang Prapatan, Jakarta Selatan 12730',
    ongkir: 15000,
    diskon: 15000,
    total: 649000,
    items: [
      {
        produkId: 'PRD-004',
        namaProduk: 'ChronoFit Watch S3 AMOLED',
        gambar: PRODUK_LIST[3].gambar,
        hargaSatuan: 649000,
        qty: 1,
        subtotal: 649000,
      },
    ],
    timeline: [
      {
        judul: 'Pesanan Dibuat lewat Chatbot AI',
        waktu: '04 Mei, 11:05',
        keterangan: 'Pesanan dikonfirmasi dari sesi konsultasi asisten AI.',
        selesai: true,
      },
      {
        judul: 'Pembayaran Terverifikasi',
        waktu: '04 Mei, 11:06',
        keterangan: 'Pembayaran QRIS berhasil diverifikasi.',
        selesai: true,
      },
      {
        judul: 'Pesanan Dikirim Kurir Instan',
        waktu: '04 Mei, 11:45',
        keterangan: 'Kurir mengantar paket langsung ke alamat penerima.',
        selesai: true,
      },
      {
        judul: 'Pesanan Diterima & Selesai',
        waktu: '04 Mei, 13:30',
        keterangan: 'Diterima langsung oleh Nadia Putri. Terima kasih!',
        selesai: true,
        aktif: true,
      },
    ],
  },
];

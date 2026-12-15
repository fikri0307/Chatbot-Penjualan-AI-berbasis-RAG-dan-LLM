# AGENTS.md — chatbotpenjualan (aplikasi SapaMart, Android)

Aturan proyek untuk agen coding. Baca seluruh file ini sebelum mengubah apa pun.

## 1. Ringkasan proyek

Aplikasi Android toko online dengan asisten belanja AI (RAG + LLM) bermaskot **SapaBot**.
Proyek ini adalah **terjemahan ulang desain Figma Make (React + Tailwind) ke Android native**.

**Penamaan (jangan dicampur):**
- Nama proyek/repositori/modul: **`chatbotpenjualan`**. Pakai nama ini untuk folder proyek, `rootProject.name`, dan nama paket (misalnya `...chatbotpenjualan`).
- Nama yang tampil di dalam aplikasi: **SapaMart**. Pakai nama ini untuk `app_name` di `strings.xml` (label aplikasi di launcher), teks di header Home, dan nilai default `appName` di layar Profil.
- Jangan mengganti nama proyek menjadi SapaMart, dan jangan menulis `chatbotpenjualan` di teks yang dilihat pengguna.

- Bahasa UI: **Bahasa Indonesia**. Teks pada desain dipakai persis seperti aslinya.
- Nama aplikasi dan nama sapaan bisa diubah pengguna di layar Profil (default: `SapaMart` dan `Nadia`).
- Data awal berupa **mock/in-memory**. Chatbot LLM/RAG disimulasikan dulu lewat repository palsu.

## 2. Sumber desain (REFERENSI, bukan untuk di-build)

Kode ekspor Figma Make ada di `docs/design-ref/`. Aturannya:

- Folder ini **hanya dibaca**. Jangan diubah, di-build, atau disalin mentah-mentah.
- Jangan menerjemahkan baris per baris dari React. Terjemahkan **hasil visual dan perilakunya** ke pola Compose.
- Jika kode referensi dan aturan di file ini bertentangan, kode referensi menang untuk urusan visual/animasi, file ini menang untuk urusan arsitektur.
- Berkas penting di referensi:
  - `App.tsx`: state global, navigasi antar layar, alur chatbot dan checkout
  - `components/screens/*`: Home, ProductDetail, CartCheckout, OrderHistory, Chatbot, ChatHistory, Profile
  - `components/Mascot.tsx`: semua ilustrasi SVG (SapaBot, logo, ikon kategori, ilustrasi kosong/sukses)
  - `components/ui/Primitives.tsx`: tombol, chip status, kartu produk, bottom nav, tombol keranjang
  - `index.css`: token warna, gradient, bayangan, keyframes animasi
  - `types/app.ts` dan `data/mockData.ts`: model data, data contoh, `formatRupiah`

> Catatan: pada saat AGENTS.md ini ditulis, isi `App.tsx`, `CartCheckoutScreen.tsx`, `ChatbotScreen.tsx`, `types/app.ts`, dan `data/mockData.ts` belum dianalisis. Baca file-file itu lebih dulu sebelum mengerjakan layar terkait dan lengkapi bagian 5, 6, dan 8 jika ada yang kurang.

## 3. Tech stack

Ubah baris bertanda TODO sesuai kondisi proyek.

- Kotlin + **Jetpack Compose** + **Material 3** (tanpa XML layout)
- Navigation Compose, ViewModel + `StateFlow`, state di-hoist ke ViewModel
- Coil untuk gambar dari URL (`gambar` pada produk)
- Arsitektur sederhana: `ui/` (screen + komponen), `data/` (model + repository mock), `navigation/`
- `applicationId`: TODO isi (disarankan berbasis nama proyek, mis. `com.example.chatbotpenjualan`)
- `minSdk`: TODO isi, `targetSdk`: TODO isi
- **Dilarang menambah library baru** di luar daftar ini tanpa konfirmasi saya.

Struktur paket yang diharapkan:

```
app/src/main/java/<package>/
  ui/theme/        Color.kt, Type.kt, Shape.kt, Theme.kt, Motion.kt
  ui/components/   komponen reusable (lihat bagian 6)
  ui/screens/      home/, detail/, cart/, orders/, chat/, history/, profile/
  ui/illustration/ SapaBot, logo, ikon kategori, ilustrasi (ImageVector/Canvas)
  navigation/      AppNavHost.kt, Screen.kt
  data/            model/, repository/ (mock), FormatRupiah.kt
```

## 4. Cara kerja (WAJIB diikuti)

1. **Rencana dulu.** Sebelum menulis kode, tampilkan rencana singkat dan tunggu persetujuan saya.
2. **Urutan kerja:** Theme (warna, tipografi, bentuk, motion) → komponen reusable → data/model → satu layar per langkah.
3. Satu layar selesai (tampil benar + animasinya) sebelum lanjut ke layar berikutnya.
4. Setiap Composable layar/komponen punya `@Preview` (terang, ukuran 390 x 844 dp).
5. Perubahan harus kecil dan terfokus. Jangan refactor file yang tidak terkait.
6. Setelah selesai satu langkah, jalankan build dan lint (bagian 9), lalu laporkan hasilnya.
7. Jika desain ambigu atau ada animasi yang tidak punya padanan langsung di Compose, **tanyakan atau jelaskan alternatifnya**, jangan menebak diam-diam.

## 5. Design tokens

Satuan: `px` pada CSS = `dp`; ukuran font `px` = `sp`.

### Warna

| Token | Hex | Pemakaian |
|---|---|---|
| primary | `#2F80ED` | tombol utama, aksen, harga, tab aktif |
| primaryDark | `#1E64C8` | pressed/hover tombol utama (`#236FD6` pada tombol besar) |
| accent (amber) | `#FFB84D` | badge keranjang, badge promo, CTA hero |
| success | `#27AE60` | stok tersedia, status selesai, toggle aktif |
| ink | `#1F2A44` | teks utama |
| muted | `#6B7A99` | teks sekunder, placeholder |
| skyTop | `#8FB8E8` | awal gradient latar |
| appBackground | `#EBF2FA` | latar di luar bingkai |
| surfaceTint | `#EAF3FF` | latar chip/ikon biru muda |
| surfaceSoft | `#F7FAFE`, `#F5F8FD`, `#F3F7FC` | latar kartu dalam, input |
| borderSoft | `#EEF3FA`, `#E6EEF8`, `#E2ECF9`, `#F0F4FA` | border & pemisah |
| lowStock | `#D97706` | stok <= 10 (selain itu `success`) |
| error / destructive | `#E53935` | ikon hapus hover (Cart), feedback negatif aktif (Chatbot) |
| errorSoft | `#FEECEC` | latar tombol feedback negatif aktif (Chatbot) |
| primaryDisabled | `#B7D2F7` | tombol kirim nonaktif saat input kosong atau bot mengetik |
| trackOff | `#CBD6E8` | switch nonaktif (Profil), ikon timeline belum selesai |
| timelineDoneLine | `#BFE5CE` | garis penghubung timeline yang sudah selesai |

Chip status pesanan/percakapan:

| Status | Background | Teks | Border | Dot |
|---|---|---|---|---|
| Diproses | `#FFF4E0` | `#B86E00` | `#FFE1B0` | `#FFB84D` |
| Dikirim / Berlangsung | `#EAF3FF` | `#2F80ED` | `#C9E0FC` | `#2F80ED` |
| Selesai | `#E7F7EE` | `#27AE60` | `#BCE8CE` | `#27AE60` |

Gradient pastel ikon kategori (diagonal kiri-atas ke kanan-bawah):

| Tone | Dari | Ke |
|---|---|---|
| sky | `#DCEBFE` | `#C2DCFA` |
| mint | `#D6F7E6` | `#B6EED1` |
| peach | `#FFE6D1` | `#FFD2B0` |
| lavender | `#EAE2FF` | `#D6C7FF` |
| yellow | `#FFF2C6` | `#FFE394` |

Gradient latar (vertikal): `.app-sky-bg` = `#8FB8E8` 0%, `#B9D5F4` 20%, `#E3EFFC` 38%, `#F7FAFE` 48%, `#FFFFFF` 55%, `#FFFFFF` 100%.
Varian `.app-sky-subtle-bg` = `#8FB8E8` 0%, `#C6DDF7` 18%, `#EDF4FD` 34%, `#F8FAFE` 48%, `#F8FAFE` 100%.
Banner hero: diagonal 135 derajat `#3C8FF8` → `#2F80ED` (52%) → `#1D62C4`.
Tombol tengah Chat AI (nav): diagonal `#4D97F7` → `#2F80ED`.
Avatar inisial Profil: diagonal `#2F80ED` → `#63A8FF`.

### Tipografi

- Font: **Plus Jakarta Sans**, bobot 400, 500, 600, 700, 800. Bundel di `res/font/` (atau Downloadable Fonts) dan jangan fallback ke font sistem.
- Skala yang dipakai desain (sp): judul layar 20 bold; sapaan 18 bold; judul detail produk 19 bold; harga detail 21 extrabold; judul header Cart/Detail 16 sampai 17 bold; judul sukses checkout 21 extrabold; total checkout 17 extrabold; judul kartu 14 sampai 16 bold; header Chatbot 14.5 bold; teks isi & bubble chat 12.5 sampai 13.5 (bubble chat line-height ~1.5x); caption/chip 10.5 sampai 12; label badge kecil (`stok` inline / tag AI) 10 semibold; label bottom nav 10.5.
- Gunakan nilai persis dari desain; jangan dibulatkan ke skala Material default.

### Bentuk (corner radius, dp)

Chip dan tombol kecil: 12 sampai 16 (tombol inline kartu chat 12, gambar inline 13, tombol `"Percakapan baru"` & pilihan kurir/pembayaran 14, kartu detail RAG 16). Tombol sedang & kartu produk inline chat: 18. Bubble typing: 20 (kiri-atas 6). Kartu produk & bubble chat: 22 (sudut ekor chat 6: kanan-bawah user, kiri-atas bot). Kartu konten: 24 sampai 26. Banner hero dan gambar detail: 26 sampai 28. Bottom nav: 28. Chip pil: penuh (rounded full).

### Bayangan

| Nama | Definisi CSS asli | Pemakaian |
|---|---|---|
| soft | `0 10 28 -6 rgba(31,42,68,.08)` + `0 2 6 -1 rgba(31,42,68,.04)` | kartu biasa |
| float | `0 16 36 -8 rgba(31,42,68,.13)` + `0 4 12 -2 rgba(47,128,237,.08)` | search bar, hero, bottom nav, bar bawah |
| blueGlow | `0 12 26 -6 rgba(47,128,237,.45)` | tombol primary |

Padanan Compose: `Modifier.shadow(elevation, shape, ambientColor, spotColor)`. Cocokkan secara visual di emulator; tidak harus identik secara angka.

### Layout umum

- Padding horizontal konten: **20 dp** (khusus stream pesan `Chatbot`: **16 dp** dengan jarak antar item **16 dp**). Grid produk: 2 kolom, jarak 12 dp. Grid kategori: 4 kolom, jarak 10 dp.
- Konten yang bisa di-scroll diberi padding bawah **112 dp** agar tidak tertutup bottom nav (untuk `Cart/Checkout` beri **128 dp** agar tidak tertutup sticky checkout bar; `Chatbot` memakai bar input menempel di bawah tanpa bottom nav).
- `MobileStatusBar` di desain (jam 09:41, sinyal, baterai) hanyalah tiruan. **Jangan diimplementasikan.** Pakai status bar sistem dan edge-to-edge dengan `WindowInsets`.
- Scrollbar tidak ditampilkan.

## 6. Komponen reusable (dari `Primitives.tsx` dan `Mascot.tsx`)

Buat sebagai Composable terpisah, dengan `@Preview`:

- `AppButton` (varian: primary, secondary, amber, outline, ghost; ukuran: sm, md, lg)
- `StatusChip`, `PromoBadge` (Terlaris memakai ikon bintang, Promo tanpa ikon), `ChatbotOrderTag`
- `ProductCard` (gambar 124 dp tinggi, badge, stok, rating, harga, harga coret, tombol tambah)
- `CartHeaderButton` (ikon tas + badge jumlah amber)
- `FloatingBottomNav` (5 slot: Beranda, Pesanan, **Chat AI** di tengah, Riwayat, Profil)
- `CategoryTileIcon` (5 tone pastel, ikon: all, audio, skincare, home, desk)
- Ilustrasi: `SapaBotMascot` (ukuran xs 28, sm 36, md 44, lg 68, hero 108), `BrandLogo`, `EmptyChatIllustration`, `OrderSuccessIllustration`

Ilustrasi SVG di `Mascot.tsx` dibuat ulang sebagai `ImageVector` atau `Canvas`/VectorDrawable dengan koordinat, warna, dan gradient yang sama. Jangan mengganti dengan ikon generik.

Ikon: desain memakai Lucide. Gunakan padanan Material Icons Extended jika bentuknya mirip, atau buat ImageVector sendiri bila tidak ada. Ikon yang dipakai: ArrowLeft, ArrowRight, Bell, BookOpen, BookOpenCheck, Check, CheckCircle2, ChevronDown, ChevronRight, ChevronUp, Circle, Clock, CreditCard, Eye, Home, MapPin, MessageSquarePlus, MessageSquareText, Minus, Package, PackageCheck, Plus, Search, Send, ShieldCheck, ShoppingBag, ShoppingCart, Sliders, Sparkles, Star, ThumbsDown, ThumbsUp, Trash2, Truck, User, X.

## 7. Layar dan perilaku

**Navigasi:**
- 7 layar (`ScreenId`): `home`, `product-detail`, `chatbot`, `chat-history`, `cart`, `orders` (daftar + detail pesanan), `profile`.
- Bottom nav tampil hanya pada `home`, `chat-history`, `orders` (saat tidak sedang membuka detail pesanan), dan `profile`. Tab Beranda aktif juga saat berada di `product-detail`.
- `product-detail` kembali ke `chatbot` jika dibuka dari chat (`previousScreen`), selain itu ke `home`. Tombol kembali di `chatbot` dan `cart` menuju `home`.
- Aksi `"Tanya AI"` / `"Tanya Asisten AI"` (Home), `"Tanya asisten tentang produk ini"` (Detail Produk), dan `"Tanya Detail Pengiriman via Chat AI"` (Detail Pesanan) membuka `chatbot` lalu langsung mengirim pesan ke percakapan aktif; sedangkan tombol `"AI"` / `"Mulai Chat"` hanya membuka `chatbot`.

**Home**
- Header: logo bulat, teks `{appName} · Belanja Cerdas AI`, sapaan `Halo, {userName}!`, tombol keranjang.
- Search bar mengambang: submit/tombol "Tanya AI" membuka chat dengan teks pencarian sebagai pertanyaan awal. Saat kosong tampil tombol kecil "AI".
- Banner hero gradient biru + SapaBot ukuran hero (animasi float) + tombol "Mulai Chat".
- 4 ubin kategori pastel (klik lagi pada yang aktif = kembali ke "semua") dan baris chip kategori yang bisa di-scroll horizontal.
- "Produk Terlaris": filter berdasarkan kategori dan teks (nama, nama kategori, deskripsi). Jika kosong, tampil kartu "tidak ditemukan" dengan tombol "Tanya Asisten AI".

**Detail Produk**
- Gambar besar tinggi 236 dp, badge, rating + jumlah terjual di pojok kanan bawah.
- Kartu info, chip keunggulan, deskripsi, garansi, kartu "Tanya asisten tentang produk ini".
- Bar bawah **menempel** (bukan ikut scroll): stepper jumlah (minimum 1, maksimum `stok`) + tombol "Tambah ke Keranjang".

**Riwayat Pesanan**
- Tab: Semua, Diproses, Dikirim, Selesai. Kartu pesanan dengan item pertama + "(+N produk lainnya)".
- Detail pesanan: ringkasan, **timeline status** (ikon selesai hijau/biru, belum selesai abu-abu, garis penghubung), rincian produk, kurir, pembayaran, total, alamat, tombol "Tanya Detail Pengiriman via Chat AI".

**Riwayat Percakapan**
- Pencarian (judul, pesan pertama, pesan terakhir), filter: Semua, Berlangsung, Selesai, "Contoh Kosong" (memaksa tampilan kosong), keadaan kosong dengan ilustrasi dan tombol "Mulai Chat Sekarang".

**Profil**
- Kartu pengguna (avatar inisial gradient, badge "Member Gold"), 3 statistik, toggle personalisasi AI, form ubah nama aplikasi dan panggilan (fallback `SapaMart` / `Nadia` jika kosong), daftar menu akun.

**Chatbot**
- Header: tombol kembali (`home`), avatar `SapaBot` (`sm`) + dot online hijau, nama `"Sapa AI Asisten"`, status `"Online · RAG + LLM"`, tombol `"Percakapan baru"` (membuat sesi baru & menandai sesi aktif sebelumnya menjadi `Selesai`).
- Stream pesan: badge tanggal + `"Jawaban terverifikasi dari katalog & FAQ"`, bubble user (kanan, `#2F80ED`), bubble bot (kiri, putih + avatar `SapaBot` `xs`).
- Kartu produk inline dalam bubble bot (jika `produkId` ada): gambar 56 dp, stok, nama, harga, tombol `"Lihat"` (ke `product-detail`) dan `"Pesan"` (tambah ke keranjang dengan `viaChatbot = true`, lalu ke `cart`).
- Chip `"Sumber jawaban"` collapsible (jika `sumberRag` ada; pesan `'msg-3'` terbuka secara default): menampilkan skor kemiripan, `tipeSumber`, `judulSumber`, dan `kutipan`.
- Baris timestamp + feedback `"Membantu?"` (`up`/`down` toggle); indikator mengetik (`isTyping`, delay simulasi 750 ms) dengan teks `"Mencari konteks RAG..."`.
- Bar bawah menempel: 4 quick reply chips (`Rekomendasi produk`, `Cek stok`, `Cara pemesanan`, `Status pesanan`), input teks, tombol kirim bulat (nonaktif saat input kosong atau `isTyping`).
- Repository RAG mock mencocokkan kata kunci produk katalog, `stok`/`tersedia`, `cara pesan`/`bayar`, `status pesanan`/`lacak`/`pengiriman`/`ord-`, dan fallback rekomendasi produk (`PRD-004`).

**Cart & Checkout**
- Header: tombol kembali (`home`), `"Keranjang & Checkout"`, total jumlah item di kanan.
- Keadaan kosong: ikon tas, `"Keranjang Masih Kosong"`, tombol `"Mulai Belanja"`.
- Keadaan terisi:
  1. Alamat Pengiriman (`{userName} · 0812-8890-4421`) + pemilih 2 kurir (`Reguler` Gratis Ongkir vs `Instan 3 Jam` Rp 18.000).
  2. Daftar Produk dengan badge `"Termasuk item Chat AI"` / `"Dari rekomendasi Chat AI"` jika `viaChatbot`, tombol hapus, stepper jumlah (`qty` menjadi 0 = hapus item, maks `stok`), dan subtotal.
  3. Metode Pembayaran (`QRIS Instan` vs `BCA Virtual Account`).
  4. Ringkasan Pesanan (diskon promo `Rp 20.000` jika `subtotal >= 400.000`).
  5. Bar bawah menempel: `"Total Tagihan"` + tombol `"Buat Pesanan"`.
- Aksi `"Buat Pesanan"`: mengurangi `stok` (min 1), menambah `terjual`, menambah `Pesanan` baru (`status = Diproses`, `dibuatLewatChatbot = true` bila ada item `viaChatbot`, langkah awal timeline sesuai sumber order), mengosongkan keranjang, lalu menampilkan layar Sukses Pesanan (`OrderSuccessIllustration`, nomor pesanan, ringkasan, `ChatbotOrderTag`, tombol `"Lihat Status Pesanan"` dan `"Kembali ke Beranda"`).

Format harga: `formatRupiah` di referensi menghasilkan format persis `Rp 1.250.000` (spasi setelah `Rp`, pemisah ribuan titik, tanpa `,00`). Di Android gunakan `NumberFormat.getNumberInstance(Locale("id", "ID"))` dengan `maximumFractionDigits = 0` dan awalan `"Rp "` (bukan `getCurrencyInstance` default yang menghasilkan `"Rp1.250.000,00"`).

## 8. Animasi dan transisi (jangan dilewatkan)

Terjemahkan ke API animasi Compose. Durasi mengikuti desain.

| Elemen | Perilaku di desain | Padanan Compose |
|---|---|---|
| SapaBot (`animated`) | `gentleFloat`: naik-turun 0 ke -4 dp, 3,6 detik, ease-in-out, berulang tanpa henti | `rememberInfiniteTransition` + `animateFloat`, `tween(1800)` bolak-balik (`RepeatMode.Reverse`), `FastOutSlowInEasing`; terapkan lewat `graphicsLayer { translationY }` |
| Indikator mengetik (3 titik) | `typingBounce` 1,2 detik, naik -4 dp dan alpha 0,4 ke 1 di 40% siklus; jeda antar titik 0 / 0,18 / 0,36 detik | infinite transition dengan `StartOffset` per titik |
| Auto-scroll `Chatbot` | `scrollIntoView({ behavior: 'smooth' })` saat jumlah pesan atau `isTyping` berubah | `LaunchedEffect(pesan.size, isTyping)` + `LazyListState.animateScrollToItem` |
| Tombol `"Pesan"` inline (Chatbot) | berubah hijau (`#27AE60`) + ikon centang + `"Dipesan"` selama **450 ms**, lalu buka Cart | state sementara + `animateColorAsState` / `AnimatedContent` |
| Chip `"Sumber jawaban"` (Chatbot) | expand/collapse kartu kutipan RAG | `AnimatedVisibility` (`expandVertically() + fadeIn()` / `shrinkVertically() + fadeOut()`) |
| Pilihan Kurir & Pembayaran (Cart) | perubahan border, latar, dan warna teks saat dipilih | `animateColorAsState` (`tween(150..200)`) |
| Tombol tekan | skala 0,98 (tombol besar), 0,95 (ikon bulat/kecil, stepper, quick reply, `"Percakapan baru"`), 0,99 (kartu daftar) saat ditekan | `animateFloatAsState` + `interactionSource.collectIsPressedAsState()` |
| Tombol tambah di `ProductCard` | berubah hijau + ikon centang + skala 1,05 selama **900 ms**, lalu kembali | state sementara + `animateColorAsState` / `AnimatedContent` |
| Tombol "Tambah ke Keranjang" (detail) | berubah hijau + centang + teks "Masuk Keranjang!" selama **1400 ms** | sama seperti di atas |
| Tombol simpan profil | hijau + "Tersimpan!" selama **1500 ms** | sama seperti di atas |
| Toggle (switch) profil | knob bergeser 20 dp, warna track `#27AE60` aktif / `#CBD6E8` mati, transisi halus | `animateDpAsState` + `animateColorAsState` |
| Ubin kategori aktif | skala 1,05 + ring biru 40% alpha; border berubah ke primary | `animateFloatAsState` + `animateColorAsState` |
| Chip tab/filter & tombol feedback | warna latar, teks, dan border berubah halus saat aktif | `animateColorAsState` |
| Tombol Chat AI (tengah nav) | skala 1,05 + warna ring `#DCEBFE` saat aktif | `animateFloatAsState` |
| Transisi hover/warna umum (`transition-all`) | 150 sampai 300 ms | `tween(150..300)` |

Catatan:
- Efek `hover:` (misalnya kartu naik sedikit, gambar membesar) **tidak berlaku di layar sentuh**. Abaikan, kecuali ada padanan tekan yang jelas.
- Efek blur latar (`backdrop-blur`) pada bottom nav, input bar Chatbot, dan bar bawah diganti latar putih semi-transparan (alpha 0,95). Jangan memakai `Modifier.blur` karena itu mengaburkan konten komponennya sendiri.
- Pada layar daftar tidak ditemukan animasi scroll khusus (parallax, header menyusut). Scroll berupa daftar biasa, sedangkan `Chatbot` melakukan auto-scroll halus ke pesan terbaru.
- Pada `App.tsx` dan pergantian state `CartCheckoutScreen`, referensi tidak mendefinisikan transisi antar layar secara eksplisit; gunakan fade/slide standar Navigation Compose dan `AnimatedContent`/`Crossfade` yang tipis dan konsisten (asumsi terukur).

## 9. Perintah build dan pengecekan

```
./gradlew assembleDebug
./gradlew lint
./gradlew test
```

Jalankan `assembleDebug` dan `lint` setelah setiap langkah. Perbaiki warning yang disebabkan perubahanmu.

## 10. Standar kode

- Kotlin idiomatik, nama berkas dan Composable dalam `PascalCase`, fungsi dan variabel `camelCase`.
- Istilah domain mengikuti desain: `Produk`, `Kategori`, `Pesanan`, `Percakapan`, `StatusPesanan`.
- Semua teks tampilan masuk `strings.xml` (Bahasa Indonesia). Jangan hardcode di Composable.
- Warna, bentuk, dan ukuran font diambil dari `ui/theme`, bukan ditulis ulang di tiap layar.
- Composable menerima state dan callback (state hoisting). Jangan menyimpan data bisnis di dalam Composable.
- Beri `contentDescription` pada ikon dan gambar yang bermakna; ukuran target sentuh minimal 48 dp.
- Tidak ada API key, token, atau rahasia di repositori. Integrasi LLM/RAG asli dikerjakan belakangan lewat antarmuka repository, dan harus lewat konfirmasi saya.

## 11. Definisi selesai (per layar)

- [ ] Tampilan cocok dengan referensi (warna, spasi, radius, font) pada emulator ukuran sekitar 390 x 844 dp
- [ ] Semua perilaku di bagian 7 berjalan, termasuk keadaan kosong
- [ ] Animasi di bagian 8 untuk layar itu sudah ada dan terasa sama
- [ ] `@Preview` tersedia, build dan lint lolos
- [ ] Tidak ada teks hardcode dan tidak ada nilai desain yang diulang di luar `ui/theme`

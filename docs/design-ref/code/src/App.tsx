import React, { useMemo, useState } from 'react';
import {
  CartItem,
  Percakapan,
  Pesanan,
  PesanChat,
  Produk,
  ScreenId,
} from './types/app';
import {
  FAQ_RAG_CHUNKS,
  formatRupiah,
  INITIAL_PERCAKAPAN,
  INITIAL_PESANAN,
  KATEGORI_LIST,
  PRODUK_LIST,
} from './data/mockData';
import { FloatingBottomNav, MobileStatusBar } from './components/ui/Primitives';
import { HomeScreen } from './components/screens/HomeScreen';
import { ProductDetailScreen } from './components/screens/ProductDetailScreen';
import { ChatbotScreen } from './components/screens/ChatbotScreen';
import { ChatHistoryScreen } from './components/screens/ChatHistoryScreen';
import { CartCheckoutScreen } from './components/screens/CartCheckoutScreen';
import { OrderHistoryScreen } from './components/screens/OrderHistoryScreen';
import { ProfileScreen } from './components/screens/ProfileScreen';
import { BrandLogo } from './components/Mascot';

const getCurrentTimeLabel = (): string => {
  const now = new Date();
  const h = String(now.getHours()).padStart(2, '0');
  const m = String(now.getMinutes()).padStart(2, '0');
  return `${h}:${m}`;
};

const SCREEN_TABS: Array<{ id: ScreenId; label: string }> = [
  { id: 'home', label: '1. Beranda' },
  { id: 'product-detail', label: '2. Detail Produk' },
  { id: 'chatbot', label: '3. Chatbot AI' },
  { id: 'chat-history', label: '4. Riwayat Chat' },
  { id: 'cart', label: '5. Keranjang' },
  { id: 'orders', label: '6. Pesanan' },
  { id: 'profile', label: '7. Profil' },
];

export default function App() {
  const [appName, setAppName] = useState<string>('SapaMart');
  const [userName, setUserName] = useState<string>('Nadia');

  const [activeScreen, setActiveScreen] = useState<ScreenId>('home');
  const [previousScreen, setPreviousScreen] = useState<ScreenId>('home');

  const [produkList, setProdukList] = useState<Produk[]>(PRODUK_LIST);
  const [selectedProdukId, setSelectedProdukId] = useState<string>(PRODUK_LIST[0].id);

  const [percakapanList, setPercakapanList] = useState<Percakapan[]>(INITIAL_PERCAKAPAN);
  const [activePercakapanId, setActivePercakapanId] = useState<string>(
    INITIAL_PERCAKAPAN[0].id
  );
  const [isBotTyping, setIsBotTyping] = useState<boolean>(false);

  const [cart, setCart] = useState<CartItem[]>([
    { produkId: 'PRD-001', qty: 1, viaChatbot: true },
    { produkId: 'PRD-002', qty: 1, viaChatbot: false },
  ]);
  const [createdOrderSuccess, setCreatedOrderSuccess] = useState<Pesanan | null>(null);

  const [pesananList, setPesananList] = useState<Pesanan[]>(INITIAL_PESANAN);
  const [selectedOrderDetail, setSelectedOrderDetail] = useState<Pesanan | null>(null);

  const selectedProduk = useMemo(
    () => produkList.find((p) => p.id === selectedProdukId) || produkList[0],
    [produkList, selectedProdukId]
  );

  const activePercakapan = useMemo(
    () =>
      percakapanList.find((c) => c.id === activePercakapanId) || percakapanList[0],
    [percakapanList, activePercakapanId]
  );

  const totalCartCount = useMemo(
    () => cart.reduce((sum, item) => sum + item.qty, 0),
    [cart]
  );

  const activeOrderCount = useMemo(
    () => pesananList.filter((o) => o.status !== 'Selesai').length,
    [pesananList]
  );

  const navigateTo = (next: ScreenId) => {
    if (next !== activeScreen) {
      setPreviousScreen(activeScreen);
    }
    if (next !== 'cart') {
      setCreatedOrderSuccess(null);
    }
    if (next !== 'orders') {
      setSelectedOrderDetail(null);
    }
    setActiveScreen(next);
  };

  const addToCart = (produk: Produk, qty = 1, viaChatbot = false) => {
    setCart((prev) => {
      const existing = prev.find((item) => item.produkId === produk.id);
      if (existing) {
        return prev.map((item) =>
          item.produkId === produk.id
            ? {
                ...item,
                qty: Math.min(produk.stok, item.qty + qty),
                viaChatbot: item.viaChatbot || viaChatbot,
              }
            : item
        );
      }
      return [...prev, { produkId: produk.id, qty, viaChatbot }];
    });
  };

  const updateCartQty = (produkId: string, delta: number) => {
    setCart((prev) =>
      prev
        .map((item) => {
          if (item.produkId !== produkId) return item;
          const prod = produkList.find((p) => p.id === produkId);
          const maxStok = prod ? prod.stok : 99;
          return { ...item, qty: Math.min(maxStok, item.qty + delta) };
        })
        .filter((item) => item.qty > 0)
    );
  };

  const removeCartItem = (produkId: string) => {
    setCart((prev) => prev.filter((item) => item.produkId !== produkId));
  };

  // Simulated RAG + LLM Engine grounded in product catalog, FAQ chunks, and live orders
  const buildRagBotResponse = (userText: string): Omit<PesanChat, 'id' | 'waktu'> => {
    const lower = userText.toLowerCase();

    // 1. Specific product matching from catalog
    const matchedProduct = produkList.find((p) => {
      const words = p.nama.toLowerCase().split(' ');
      return (
        lower.includes(p.nama.toLowerCase()) ||
        words.some((w) => w.length >= 4 && lower.includes(w)) ||
        (p.id === 'PRD-001' && (lower.includes('earbud') || lower.includes('headphone') || lower.includes('audio'))) ||
        (p.id === 'PRD-002' && (lower.includes('serum') || lower.includes('ceramide') || lower.includes('kulit'))) ||
        (p.id === 'PRD-003' && (lower.includes('tumbler') || lower.includes('botol') || lower.includes('kopi'))) ||
        (p.id === 'PRD-004' && (lower.includes('jam') || lower.includes('smartwatch') || lower.includes('watch'))) ||
        (p.id === 'PRD-005' && (lower.includes('keyboard') || lower.includes('ketik'))) ||
        (p.id === 'PRD-006' && (lower.includes('toner') || lower.includes('mist')))
      );
    });

    if (matchedProduct) {
      return {
        pengirim: 'bot',
        teks: `${matchedProduct.nama} tersedia dengan harga ${formatRupiah(
          matchedProduct.harga
        )} (stok: ${matchedProduct.stok} unit). Keunggulan utamanya: ${matchedProduct.keunggulan.join(
          ', '
        )}, dilengkapi ${matchedProduct.garansi}. Kamu bisa lihat detailnya atau pesan langsung di bawah ini:`,
        produkId: matchedProduct.id,
        sumberRag: {
          dokumenId: `${matchedProduct.id}-RAG`,
          judulSumber: `Deskripsi Produk: ${matchedProduct.nama}`,
          tipeSumber: 'Deskripsi Produk',
          kutipan: `${matchedProduct.deskripsi} (${matchedProduct.garansi})`,
          skorKemiripan: 0.95,
        },
        feedback: null,
      };
    }

    // 2. Quick reply: Cek stok
    if (lower.includes('stok') || lower.includes('tersedia')) {
      const topStock = produkList
        .slice(0, 3)
        .map((p) => `${p.nama} (${p.stok} unit)`)
        .join(', ');
      return {
        pengirim: 'bot',
        teks: `Berdasarkan data gudang real-time saat ini, seluruh produk utama siap dikirim hari ini: ${topStock}. Sebutkan nama produk jika ingin saya cekkan varian tertentu!`,
        produkId: produkList[1].id,
        sumberRag: FAQ_RAG_CHUNKS.cekStokUmum,
        feedback: null,
      };
    }

    // 3. Quick reply: Cara pemesanan
    if (lower.includes('cara pesan') || lower.includes('cara pemesanan') || lower.includes('bayar')) {
      return {
        pengirim: 'bot',
        teks: 'Cara memesan sangat mudah: 1) Pilih tombol "Pesan" langsung pada kartu produk di chat ini atau tekan "+ Keranjang" di katalog, 2) Periksa alamat & pilih kurir Gratis Ongkir, 3) Klik "Buat Pesanan" dan selesaikan pembayaran QRIS / Virtual Account.',
        sumberRag: FAQ_RAG_CHUNKS.caraPemesanan,
        feedback: null,
      };
    }

    // 4. Quick reply: Status pesanan
    if (lower.includes('status pesanan') || lower.includes('lacak') || lower.includes('pengiriman') || lower.includes('ord-')) {
      const latestOrder = pesananList[0];
      return {
        pengirim: 'bot',
        teks: latestOrder
          ? `Pesanan terakhirmu #${latestOrder.id} saat ini berstatus "${latestOrder.status}" menggunakan ${latestOrder.kurir} dengan total ${formatRupiah(
              latestOrder.total
            )}. Kamu dapat memantau timeline lengkapnya di menu Pesanan.`
          : 'Saat ini belum ada pesanan aktif. Yuk pilih produk favoritmu dan buat pesanan pertama!',
        sumberRag: FAQ_RAG_CHUNKS.statusPesanan,
        feedback: null,
      };
    }

    // 5. Default / Rekomendasi produk
    const recommended = produkList[3]; // ChronoFit Watch S3 AMOLED
    return {
      pengirim: 'bot',
      teks: `Tentu, ${userName}! Salah satu produk paling direkomendasikan minggu ini adalah ${recommended.nama} yang sedang promo menjadi ${formatRupiah(
        recommended.harga
      )}. Layar AMOLED jernih, baterai awet 10 hari, dan garansi resmi 12 bulan.`,
      produkId: recommended.id,
      sumberRag: {
        dokumenId: `${recommended.id}-REC`,
        judulSumber: `Katalog Unggulan: ${recommended.nama}`,
        tipeSumber: 'Deskripsi Produk',
        kutipan: recommended.deskripsi,
        skorKemiripan: 0.93,
      },
      feedback: null,
    };
  };

  const sendMessageInChat = (text: string, targetConvId?: string) => {
    const convId = targetConvId || activePercakapanId;
    const timeStr = getCurrentTimeLabel();
    const userMsg: PesanChat = {
      id: `u-${Date.now()}`,
      pengirim: 'user',
      teks: text,
      waktu: timeStr,
    };

    setPercakapanList((prev) =>
      prev.map((c) => {
        if (c.id !== convId) return c;
        const updatedTitle =
          c.pesan.length <= 1 ? text.slice(0, 38) + (text.length > 38 ? '...' : '') : c.judul;
        return {
          ...c,
          judul: updatedTitle,
          waktuTerakhir: timeStr,
          status: 'Berlangsung',
          pesan: [...c.pesan, userMsg],
        };
      })
    );

    setIsBotTyping(true);
    setTimeout(() => {
      const replyPayload = buildRagBotResponse(text);
      const replyTime = getCurrentTimeLabel();
      const botMsg: PesanChat = {
        id: `b-${Date.now()}`,
        waktu: replyTime,
        ...replyPayload,
      };
      setPercakapanList((prev) =>
        prev.map((c) =>
          c.id === convId
            ? {
                ...c,
                waktuTerakhir: replyTime,
                pesan: [...c.pesan, botMsg],
              }
            : c
        )
      );
      setIsBotTyping(false);
    }, 750);
  };

  const handleStartNewConversation = (initialPrompt?: string) => {
    const timeStr = getCurrentTimeLabel();
    const newId = `PRC-2025-0${percakapanList.length + 20}`;
    const newConv: Percakapan = {
      id: newId,
      judul: initialPrompt
        ? initialPrompt.slice(0, 36)
        : 'Konsultasi Belanja Baru',
      tanggal: `Hari ini, ${timeStr}`,
      waktuTerakhir: timeStr,
      status: 'Berlangsung',
      pesan: [
        {
          id: `welcome-${Date.now()}`,
          pengirim: 'bot',
          teks: `Halo ${userName}! Percakapan baru dimulai. Tanyakan rekomendasi produk, detail spesifikasi, cek stok, atau cara pemesanan ya!`,
          waktu: timeStr,
          feedback: null,
        },
      ],
    };

    // Mark previous ongoing chats as Selesai when starting a fresh session
    setPercakapanList((prev) => [
      newConv,
      ...prev.map((c) =>
        c.id === activePercakapanId ? { ...c, status: 'Selesai' as const } : c
      ),
    ]);
    setActivePercakapanId(newId);
    navigateTo('chatbot');

    if (initialPrompt) {
      setTimeout(() => {
        sendMessageInChat(initialPrompt, newId);
      }, 80);
    }
  };

  const handleFeedback = (pesanId: string, vote: 'up' | 'down') => {
    setPercakapanList((prev) =>
      prev.map((c) =>
        c.id !== activePercakapanId
          ? c
          : {
              ...c,
              pesan: c.pesan.map((m) =>
                m.id === pesanId
                  ? { ...m, feedback: m.feedback === vote ? null : vote }
                  : m
              ),
            }
      )
    );
  };

  const handleCreateOrder = ({
    kurir,
    ongkir,
    pembayaran,
  }: {
    kurir: string;
    ongkir: number;
    pembayaran: string;
  }) => {
    const itemsDetail = cart
      .map((ci) => {
        const prod = produkList.find((p) => p.id === ci.produkId);
        if (!prod) return null;
        return {
          produkId: prod.id,
          namaProduk: prod.nama,
          gambar: prod.gambar,
          hargaSatuan: prod.harga,
          qty: ci.qty,
          subtotal: prod.harga * ci.qty,
        };
      })
      .filter((x): x is NonNullable<typeof x> => x !== null);

    if (itemsDetail.length === 0) return;

    const subtotal = itemsDetail.reduce((s, i) => s + i.subtotal, 0);
    const diskon = subtotal >= 400000 ? 20000 : 0;
    const total = Math.max(0, subtotal + ongkir - diskon);
    const fromChatbot = cart.some((c) => c.viaChatbot);
    const timeStr = getCurrentTimeLabel();
    const randomDigits = Math.floor(720 + Math.random() * 260);
    const newOrder: Pesanan = {
      id: `ORD-20250518-${randomDigits}`,
      tanggal: `Hari ini, ${timeStr}`,
      status: 'Diproses',
      dibuatLewatChatbot: fromChatbot,
      metodePembayaran: pembayaran,
      kurir,
      alamat: `${userName} Putri · Jl. Kemang Raya No. 42, Mampang Prapatan, Jakarta Selatan 12730`,
      ongkir,
      diskon,
      total,
      items: itemsDetail,
      timeline: [
        {
          judul: fromChatbot ? 'Pesanan Dibuat lewat Chatbot AI' : 'Pesanan Dibuat',
          waktu: `Hari ini, ${timeStr}`,
          keterangan: fromChatbot
            ? 'Pesanan berhasil dibuat dari rekomendasi asisten AI.'
            : 'Pesanan diterima oleh sistem toko.',
          selesai: true,
        },
        {
          judul: 'Pembayaran Terverifikasi & Sedang Diproses',
          waktu: `Hari ini, ${timeStr}`,
          keterangan: `Pembayaran via ${pembayaran} berhasil dikonfirmasi. Gudang sedang mengemas barang.`,
          selesai: true,
          aktif: true,
        },
        {
          judul: 'Diserahkan ke Kurir',
          waktu: 'Segera',
          keterangan: `Menunggu penjemputan mitra ${kurir}.`,
          selesai: false,
        },
        {
          judul: 'Pesanan Selesai',
          waktu: '-',
          keterangan: 'Paket tiba di alamat penerima.',
          selesai: false,
        },
      ],
    };

    // Decrement product stock realistically
    setProdukList((prev) =>
      prev.map((prod) => {
        const bought = cart.find((c) => c.produkId === prod.id);
        return bought
          ? {
              ...prod,
              stok: Math.max(1, prod.stok - bought.qty),
              terjual: prod.terjual + bought.qty,
            }
          : prod;
      })
    );

    setPesananList((prev) => [newOrder, ...prev]);
    setCart([]);
    setCreatedOrderSuccess(newOrder);
  };

  // Determine whether FloatingBottomNav is shown on current screen
  const showBottomNav =
    activeScreen === 'home' ||
    activeScreen === 'chat-history' ||
    (activeScreen === 'orders' && !selectedOrderDetail) ||
    activeScreen === 'profile';

  return (
    <div className="min-h-screen w-full bg-gradient-to-br from-[#DCE9F8] via-[#EAF2FC] to-[#DDE9F7] flex flex-col items-center justify-center py-4 px-2 sm:py-6">
      {/* Studio Quick Screen Switcher Bar (outside the 390x844 mobile frame for instant design inspection) */}
      <div className="hidden sm:flex items-center gap-1.5 mb-4 px-3 py-1.5 rounded-full bg-white/80 backdrop-blur-md shadow-soft border border-white max-w-full overflow-x-auto no-scrollbar">
        <div className="flex items-center gap-1.5 pr-2 border-r border-[#E2ECF9] mr-1 shrink-0">
          <BrandLogo size={22} />
          <span className="text-[12px] font-bold text-[#1F2A44]">{appName}</span>
          <span className="text-[10.5px] text-[#6B7A99] font-medium">390×844</span>
        </div>
        {SCREEN_TABS.map((tab) => {
          const isCurrent = activeScreen === tab.id;
          return (
            <button
              key={tab.id}
              type="button"
              onClick={() => navigateTo(tab.id)}
              className={`px-3 py-1 rounded-full text-[11.5px] whitespace-nowrap transition-all ${
                isCurrent
                  ? 'bg-[#2F80ED] text-white font-bold shadow-xs'
                  : 'text-[#6B7A99] hover:text-[#1F2A44] font-medium'
              }`}
            >
              {tab.label}
            </button>
          );
        })}
      </div>

      {/* Exact 390x844 Mobile App Frame */}
      <main
        className="relative w-[390px] h-[844px] max-w-full rounded-[42px] overflow-hidden shadow-[0_28px_70px_-15px_rgba(31,42,68,0.28)] border-[7px] border-[#FFFFFF] ring-1 ring-[#C9DCF5] flex flex-col app-sky-bg shrink-0"
        aria-label={`Aplikasi Mobile ${appName}`}
      >
        {/* Mobile Status Bar */}
        <MobileStatusBar />

        {/* Screen 1: HOME */}
        {activeScreen === 'home' && (
          <HomeScreen
            appName={appName}
            userName={userName}
            kategoriList={KATEGORI_LIST}
            produkList={produkList}
            cartCount={totalCartCount}
            onOpenCart={() => navigateTo('cart')}
            onSelectProduk={(prod) => {
              setSelectedProdukId(prod.id);
              navigateTo('product-detail');
            }}
            onAddToCart={(prod) => addToCart(prod, 1, false)}
            onStartChat={(initialQ) => {
              if (initialQ) {
                navigateTo('chatbot');
                sendMessageInChat(initialQ);
              } else {
                navigateTo('chatbot');
              }
            }}
          />
        )}

        {/* Screen 2: PRODUCT DETAIL */}
        {activeScreen === 'product-detail' && (
          <ProductDetailScreen
            produk={selectedProduk}
            cartCount={totalCartCount}
            onBack={() =>
              navigateTo(
                previousScreen === 'chatbot' ? 'chatbot' : 'home'
              )
            }
            onOpenCart={() => navigateTo('cart')}
            onAddToCartWithQty={(prod, qty) => addToCart(prod, qty, false)}
            onAskAssistantAboutProduct={(prod) => {
              navigateTo('chatbot');
              sendMessageInChat(
                `Tolong jelaskan keunggulan dan stok dari ${prod.nama}`
              );
            }}
          />
        )}

        {/* Screen 3: CHATBOT (RAG + LLM) */}
        {activeScreen === 'chatbot' && (
          <ChatbotScreen
            percakapan={activePercakapan}
            produkList={produkList}
            isTyping={isBotTyping}
            onBack={() => navigateTo('home')}
            onNewConversation={() => handleStartNewConversation()}
            onSendMessage={(txt) => sendMessageInChat(txt)}
            onFeedback={handleFeedback}
            onViewProduct={(prod) => {
              setSelectedProdukId(prod.id);
              navigateTo('product-detail');
            }}
            onOrderProductFromChat={(prod) => {
              addToCart(prod, 1, true);
              navigateTo('cart');
            }}
          />
        )}

        {/* Screen 4: CHAT HISTORY */}
        {activeScreen === 'chat-history' && (
          <ChatHistoryScreen
            percakapanList={percakapanList}
            onSelectPercakapan={(id) => {
              setActivePercakapanId(id);
              navigateTo('chatbot');
            }}
            onStartNewChat={() => handleStartNewConversation()}
          />
        )}

        {/* Screen 5: CART & CHECKOUT */}
        {activeScreen === 'cart' && (
          <CartCheckoutScreen
            userName={userName}
            cart={cart}
            produkList={produkList}
            createdOrder={createdOrderSuccess}
            onBack={() => navigateTo('home')}
            onUpdateQty={updateCartQty}
            onRemoveItem={removeCartItem}
            onCreateOrder={handleCreateOrder}
            onViewCreatedOrder={(ord) => {
              setCreatedOrderSuccess(null);
              setSelectedOrderDetail(ord);
              setActiveScreen('orders');
            }}
            onContinueShopping={() => {
              setCreatedOrderSuccess(null);
              navigateTo('home');
            }}
          />
        )}

        {/* Screen 6: ORDER HISTORY */}
        {activeScreen === 'orders' && (
          <OrderHistoryScreen
            pesananList={pesananList}
            selectedOrder={selectedOrderDetail}
            onSelectOrder={setSelectedOrderDetail}
            onAskOrderStatusInChat={(ord) => {
              setSelectedOrderDetail(null);
              navigateTo('chatbot');
              sendMessageInChat(`Bagaimana status pengiriman pesanan ${ord.id}?`);
            }}
          />
        )}

        {/* Screen 7: PROFILE */}
        {activeScreen === 'profile' && (
          <ProfileScreen
            appName={appName}
            userName={userName}
            totalOrders={pesananList.length}
            totalChats={percakapanList.length}
            onUpdateProfile={(nextApp, nextUser) => {
              setAppName(nextApp);
              setUserName(nextUser);
            }}
            onOpenChat={() => navigateTo('chatbot')}
          />
        )}

        {/* Floating White Pill Bottom Navigation (5 Items with Raised Central Chat AI Button) */}
        {showBottomNav && (
          <FloatingBottomNav
            activeScreen={activeScreen}
            onNavigate={navigateTo}
            activeOrderCount={activeOrderCount}
          />
        )}
      </main>
    </div>
  );
}

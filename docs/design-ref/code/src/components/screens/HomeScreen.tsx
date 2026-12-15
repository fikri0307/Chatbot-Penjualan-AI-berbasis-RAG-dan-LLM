import React, { useState } from 'react';
import { ArrowRight, Search, Sparkles, X } from 'lucide-react';
import { Kategori, Produk } from '../../types/app';
import { BrandLogo, CategoryTileIcon, SapaBotMascot } from '../Mascot';
import { CartHeaderButton, ProductCard } from '../ui/Primitives';

interface HomeScreenProps {
  appName: string;
  userName: string;
  kategoriList: Kategori[];
  produkList: Produk[];
  cartCount: number;
  onOpenCart: () => void;
  onSelectProduk: (produk: Produk) => void;
  onAddToCart: (produk: Produk) => void;
  onStartChat: (initialQuestion?: string) => void;
}

export const HomeScreen: React.FC<HomeScreenProps> = ({
  appName,
  userName,
  kategoriList,
  produkList,
  cartCount,
  onOpenCart,
  onSelectProduk,
  onAddToCart,
  onStartChat,
}) => {
  const [selectedKategori, setSelectedKategori] = useState<string>('semua');
  const [searchQuery, setSearchQuery] = useState<string>('');

  const filteredProduk = produkList.filter((item) => {
    const matchKat = selectedKategori === 'semua' || item.kategoriId === selectedKategori;
    const q = searchQuery.trim().toLowerCase();
    const matchSearch =
      !q ||
      item.nama.toLowerCase().includes(q) ||
      item.kategoriNama.toLowerCase().includes(q) ||
      item.deskripsi.toLowerCase().includes(q);
    return matchKat && matchSearch;
  });

  // Four featured pastel category tiles (mint, peach, lavender, light yellow)
  const pastelTiles = kategoriList.filter((k) => k.id !== 'semua');

  const handleSearchSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (searchQuery.trim()) {
      onStartChat(searchQuery.trim());
    }
  };

  return (
    <div className="flex-1 overflow-y-auto no-scrollbar pb-28">
      {/* Header: Circular Logo, Greeting, Cart Badge */}
      <header className="px-5 pt-2 pb-3 flex items-center justify-between">
        <div className="flex items-center gap-3">
          <div className="rounded-full shadow-soft">
            <BrandLogo size={40} />
          </div>
          <div>
            <p className="text-[11.5px] font-semibold text-[#1F2A44]/75 tracking-tight">
              {appName} · Belanja Cerdas AI
            </p>
            <h1 className="text-[18px] font-bold text-[#1F2A44] leading-tight">
              Halo, {userName}!
            </h1>
          </div>
        </div>
        <CartHeaderButton count={cartCount} onClick={onOpenCart} />
      </header>

      {/* Floating Search Bar */}
      <div className="px-5 mt-1">
        <form
          onSubmit={handleSearchSubmit}
          className="bg-white rounded-[22px] pl-4 pr-2 py-2 shadow-float border border-white/80 flex items-center gap-2.5"
        >
          <Search className="w-[18px] h-[18px] text-[#6B7A99] shrink-0" />
          <input
            type="text"
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
            placeholder="Cari produk atau tanya asisten..."
            className="w-full bg-transparent text-[13.5px] text-[#1F2A44] placeholder:text-[#6B7A99] focus:outline-none"
          />
          {searchQuery ? (
            <div className="flex items-center gap-1 shrink-0">
              <button
                type="button"
                onClick={() => setSearchQuery('')}
                className="p-1 text-[#6B7A99] hover:text-[#1F2A44]"
                aria-label="Hapus pencarian"
              >
                <X className="w-4 h-4" />
              </button>
              <button
                type="submit"
                className="px-2.5 py-1.5 rounded-[14px] bg-[#2F80ED] text-white text-[11.5px] font-semibold inline-flex items-center gap-1"
              >
                <Sparkles className="w-3 h-3" />
                Tanya AI
              </button>
            </div>
          ) : (
            <button
              type="button"
              onClick={() => onStartChat()}
              className="px-2.5 py-1.5 rounded-[14px] bg-[#EAF3FF] text-[#2F80ED] text-[11.5px] font-semibold inline-flex items-center gap-1 shrink-0 hover:bg-[#DCEBFC] transition-colors"
            >
              <Sparkles className="w-3 h-3" />
              AI
            </button>
          )}
        </form>
      </div>

      {/* Hero AI Chatbot Banner Card with Gradient Blue & Original Mascot */}
      <section className="px-5 mt-4">
        <div
          className="relative overflow-hidden rounded-[26px] p-4 text-white shadow-float"
          style={{
            background: 'linear-gradient(135deg, #3C8FF8 0%, #2F80ED 52%, #1D62C4 100%)',
          }}
        >
          {/* Soft decorative light orbs */}
          <div className="absolute -top-8 -right-6 w-32 h-32 rounded-full bg-white/15 blur-md pointer-events-none" />
          <div className="absolute bottom-0 right-20 w-20 h-20 rounded-full bg-[#8FB8E8]/25 blur-md pointer-events-none" />

          <div className="relative z-10 flex items-center justify-between gap-2">
            <div className="max-w-[205px]">
              <span className="inline-flex items-center gap-1 px-2.5 py-0.5 rounded-full bg-white/20 backdrop-blur-xs text-[10.5px] font-semibold tracking-wide">
                <Sparkles className="w-3 h-3 text-[#FFB84D]" />
                Asisten RAG + LLM
              </span>
              <h2 className="mt-2 text-[17px] font-bold leading-[1.28]">
                Bingung pilih produk? Tanya asisten AI
              </h2>
              <p className="mt-1 text-[11.5px] text-white/85 leading-relaxed">
                Cek stok, rekomendasi & pesan instan lewat obrolan pintar.
              </p>
              <button
                type="button"
                onClick={() => onStartChat()}
                className="mt-3 px-4 py-2 rounded-[16px] bg-[#FFB84D] hover:bg-[#FFC46B] active:scale-95 text-[#1F2A44] text-[12.5px] font-bold inline-flex items-center gap-1.5 shadow-sm transition-all"
              >
                Mulai Chat
                <ArrowRight className="w-3.5 h-3.5 stroke-[2.5]" />
              </button>
            </div>

            <div className="shrink-0 -mr-1">
              <SapaBotMascot size="hero" animated />
            </div>
          </div>
        </div>
      </section>

      {/* Pastel 3D Category Illustration Tiles (Mint, Peach, Lavender, Light Yellow) */}
      <section className="px-5 mt-5">
        <div className="grid grid-cols-4 gap-2.5">
          {pastelTiles.map((kat) => {
            const isActive = selectedKategori === kat.id;
            return (
              <button
                key={kat.id}
                type="button"
                onClick={() =>
                  setSelectedKategori((prev) => (prev === kat.id ? 'semua' : kat.id))
                }
                className={`bg-white rounded-[20px] py-2.5 px-1.5 shadow-soft border transition-all flex flex-col items-center gap-1.5 ${
                  isActive
                    ? 'border-[#2F80ED] bg-[#F5F9FF]'
                    : 'border-[#EEF3FA] hover:border-[#D7E5F8]'
                }`}
              >
                <CategoryTileIcon pastel={kat.pastel} iconKey={kat.iconKey} active={isActive} />
                <span
                  className={`text-[11.5px] leading-tight ${
                    isActive ? 'font-bold text-[#2F80ED]' : 'font-semibold text-[#1F2A44]'
                  }`}
                >
                  {kat.nama}
                </span>
              </button>
            );
          })}
        </div>
      </section>

      {/* Horizontal Category Chips (from "kategori" table) */}
      <section className="mt-4">
        <div className="px-5 flex items-center gap-2 overflow-x-auto no-scrollbar pb-1">
          {kategoriList.map((kat) => {
            const active = selectedKategori === kat.id;
            return (
              <button
                key={kat.id}
                type="button"
                onClick={() => setSelectedKategori(kat.id)}
                className={`px-3.5 py-1.5 rounded-full text-[12.5px] whitespace-nowrap transition-all ${
                  active
                    ? 'bg-[#2F80ED] text-white font-semibold shadow-xs'
                    : 'bg-white text-[#6B7A99] font-medium border border-[#E6EEF8] hover:text-[#1F2A44]'
                }`}
              >
                {kat.nama}
              </button>
            );
          })}
        </div>
      </section>

      {/* Produk Terlaris - 2-Column Product Grid */}
      <section className="px-5 mt-5">
        <div className="flex items-center justify-between mb-3">
          <div>
            <h2 className="text-[18px] font-semibold text-[#1F2A44]">Produk Terlaris</h2>
            <p className="text-[12px] text-[#6B7A99]">
              Pilihan favorit pelanggan minggu ini
            </p>
          </div>
          {selectedKategori !== 'semua' && (
            <button
              type="button"
              onClick={() => setSelectedKategori('semua')}
              className="text-[12px] font-semibold text-[#2F80ED]"
            >
              Lihat Semua
            </button>
          )}
        </div>

        {filteredProduk.length === 0 ? (
          <div className="bg-white rounded-[24px] p-6 text-center shadow-soft border border-[#EEF3FA]">
            <p className="text-[14px] font-semibold text-[#1F2A44]">
              Produk &ldquo;{searchQuery}&rdquo; tidak ditemukan
            </p>
            <p className="mt-1 text-[12px] text-[#6B7A99]">
              Coba tanyakan ke asisten AI agar dicarikan alternatif terbaik.
            </p>
            <button
              type="button"
              onClick={() => onStartChat(`Tolong carikan produk ${searchQuery}`)}
              className="mt-3 px-4 py-2 rounded-[16px] bg-[#2F80ED] text-white text-[12.5px] font-semibold inline-flex items-center gap-1.5"
            >
              <Sparkles className="w-3.5 h-3.5" />
              Tanya Asisten AI
            </button>
          </div>
        ) : (
          <div className="grid grid-cols-2 gap-3">
            {filteredProduk.map((produk) => (
              <ProductCard
                key={produk.id}
                produk={produk}
                onSelect={onSelectProduk}
                onAddToCart={onAddToCart}
              />
            ))}
          </div>
        )}
      </section>
    </div>
  );
};

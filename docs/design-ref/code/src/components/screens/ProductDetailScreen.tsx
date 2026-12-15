import React, { useState } from 'react';
import {
  ArrowLeft,
  Check,
  ChevronRight,
  Minus,
  Plus,
  ShieldCheck,
  ShoppingCart,
  Sparkles,
  Star,
} from 'lucide-react';
import { Produk } from '../../types/app';
import { formatRupiah } from '../../data/mockData';
import { SapaBotMascot } from '../Mascot';
import { CartHeaderButton, PromoBadge } from '../ui/Primitives';

interface ProductDetailScreenProps {
  produk: Produk;
  cartCount: number;
  onBack: () => void;
  onOpenCart: () => void;
  onAddToCartWithQty: (produk: Produk, qty: number) => void;
  onAskAssistantAboutProduct: (produk: Produk) => void;
}

export const ProductDetailScreen: React.FC<ProductDetailScreenProps> = ({
  produk,
  cartCount,
  onBack,
  onOpenCart,
  onAddToCartWithQty,
  onAskAssistantAboutProduct,
}) => {
  const [qty, setQty] = useState<number>(1);
  const [addedToast, setAddedToast] = useState<boolean>(false);

  const handleAdd = () => {
    onAddToCartWithQty(produk, qty);
    setAddedToast(true);
    setTimeout(() => setAddedToast(false), 1400);
  };

  return (
    <div className="flex-1 flex flex-col min-h-0 relative">
      {/* Top Navigation */}
      <header className="px-5 pt-2 pb-2.5 flex items-center justify-between shrink-0">
        <button
          type="button"
          onClick={onBack}
          aria-label="Kembali"
          className="w-10 h-10 rounded-full bg-white/95 shadow-soft flex items-center justify-center text-[#1F2A44] active:scale-95 transition-transform"
        >
          <ArrowLeft className="w-5 h-5" />
        </button>
        <h1 className="text-[16px] font-bold text-[#1F2A44]">Detail Produk</h1>
        <CartHeaderButton count={cartCount} onClick={onOpenCart} />
      </header>

      {/* Scrollable Body */}
      <div className="flex-1 overflow-y-auto no-scrollbar px-5 pb-28">
        {/* Large Product Image */}
        <div className="relative w-full h-[236px] rounded-[28px] overflow-hidden bg-white shadow-soft border border-white">
          <img
            src={produk.gambar}
            alt={produk.nama}
            className="w-full h-full object-cover"
          />
          {produk.badge && (
            <div className="absolute top-3.5 left-3.5">
              <PromoBadge label={produk.badge} />
            </div>
          )}
          <div className="absolute bottom-3 right-3 px-3 py-1 rounded-full bg-white/90 backdrop-blur-xs text-[12px] font-semibold text-[#1F2A44] flex items-center gap-1 shadow-xs">
            <Star className="w-3.5 h-3.5 fill-[#FFB84D] text-[#FFB84D]" />
            {produk.rating}
            <span className="text-[#6B7A99] font-normal">· {produk.terjual} terjual</span>
          </div>
        </div>

        {/* Main Product Info Card */}
        <div className="mt-4 bg-white rounded-[26px] p-4 shadow-soft border border-[#EEF3FA]">
          <div className="flex items-center justify-between gap-2">
            <span className="px-3 py-1 rounded-full bg-[#EAF3FF] text-[#2F80ED] text-[11.5px] font-semibold">
              {produk.kategoriNama}
            </span>
            <span className="inline-flex items-center gap-1.5 px-2.5 py-1 rounded-full bg-[#E7F7EE] text-[#27AE60] text-[11.5px] font-semibold">
              <span className="w-1.5 h-1.5 rounded-full bg-[#27AE60]" />
              Stok Tersedia ({produk.stok} unit)
            </span>
          </div>

          <h2 className="mt-3 text-[19px] font-bold text-[#1F2A44] leading-snug">
            {produk.nama}
          </h2>

          <div className="mt-2 flex items-baseline gap-2.5">
            <span className="text-[21px] font-extrabold text-[#2F80ED]">
              {formatRupiah(produk.harga)}
            </span>
            {produk.hargaCoret && (
              <span className="text-[13px] text-[#6B7A99] line-through">
                {formatRupiah(produk.hargaCoret)}
              </span>
            )}
          </div>

          {/* Key Highlights Chips */}
          <div className="mt-3.5 flex flex-wrap gap-1.5">
            {produk.keunggulan.map((fitur) => (
              <span
                key={fitur}
                className="px-2.5 py-1 rounded-[12px] bg-[#F5F8FD] text-[#1F2A44] text-[11.5px] font-medium border border-[#E7EFFA]"
              >
                {fitur}
              </span>
            ))}
          </div>

          <div className="mt-4 pt-3.5 border-t border-[#F0F4FA]">
            <h3 className="text-[14px] font-semibold text-[#1F2A44]">Deskripsi Produk</h3>
            <p className="mt-1.5 text-[13.5px] text-[#6B7A99] leading-[1.6]">
              {produk.deskripsi}
            </p>
          </div>

          <div className="mt-3.5 flex items-center gap-2 text-[12px] text-[#27AE60] font-medium bg-[#F2FBF6] px-3 py-2 rounded-[14px]">
            <ShieldCheck className="w-4 h-4 shrink-0" />
            <span>{produk.garansi}</span>
          </div>
        </div>

        {/* Rounded Card: "Tanya asisten tentang produk ini" */}
        <button
          type="button"
          onClick={() => onAskAssistantAboutProduct(produk)}
          className="mt-3.5 w-full text-left bg-gradient-to-r from-[#EAF3FF] via-[#F2F7FF] to-white rounded-[24px] p-3.5 shadow-soft border border-[#CFE2FC] flex items-center justify-between gap-3 hover:border-[#2F80ED] active:scale-[0.99] transition-all"
        >
          <div className="flex items-center gap-3">
            <div className="w-12 h-12 rounded-[18px] bg-white shadow-xs flex items-center justify-center shrink-0">
              <SapaBotMascot size="sm" />
            </div>
            <div>
              <div className="flex items-center gap-1.5">
                <span className="text-[13.5px] font-bold text-[#1F2A44]">
                  Tanya asisten tentang produk ini
                </span>
                <Sparkles className="w-3.5 h-3.5 text-[#2F80ED] shrink-0" />
              </div>
              <p className="mt-0.5 text-[12px] text-[#6B7A99]">
                Cek kecocokan, detail spesifikasi & simulasi promo
              </p>
            </div>
          </div>
          <div className="w-8 h-8 rounded-full bg-[#2F80ED] text-white flex items-center justify-center shrink-0">
            <ChevronRight className="w-4 h-4" />
          </div>
        </button>
      </div>

      {/* Sticky Bottom Bar: Quantity Stepper + "Tambah ke Keranjang" */}
      <div className="absolute bottom-0 left-0 right-0 bg-white/95 backdrop-blur-md px-5 pt-3 pb-5 border-t border-[#E8EFFA] shadow-float z-20">
        <div className="flex items-center gap-3">
          {/* Stepper */}
          <div className="h-12 px-2 rounded-[18px] bg-[#F3F7FD] border border-[#E2ECF9] flex items-center gap-2.5 shrink-0">
            <button
              type="button"
              onClick={() => setQty((q) => Math.max(1, q - 1))}
              aria-label="Kurangi jumlah"
              className="w-8 h-8 rounded-[12px] bg-white text-[#1F2A44] shadow-2xs flex items-center justify-center active:scale-95 disabled:opacity-40"
              disabled={qty <= 1}
            >
              <Minus className="w-3.5 h-3.5 stroke-[2.5]" />
            </button>
            <span className="w-5 text-center text-[14px] font-bold text-[#1F2A44]">{qty}</span>
            <button
              type="button"
              onClick={() => setQty((q) => Math.min(produk.stok, q + 1))}
              aria-label="Tambah jumlah"
              className="w-8 h-8 rounded-[12px] bg-white text-[#1F2A44] shadow-2xs flex items-center justify-center active:scale-95"
            >
              <Plus className="w-3.5 h-3.5 stroke-[2.5]" />
            </button>
          </div>

          {/* Primary CTA */}
          <button
            type="button"
            onClick={handleAdd}
            className={`flex-1 h-12 rounded-[18px] font-bold text-[14px] text-white flex items-center justify-center gap-2 transition-all ${
              addedToast
                ? 'bg-[#27AE60]'
                : 'bg-[#2F80ED] hover:bg-[#236FD6] shadow-blue-glow active:scale-[0.98]'
            }`}
          >
            {addedToast ? (
              <>
                <Check className="w-4 h-4 stroke-[2.6]" />
                Masuk Keranjang!
              </>
            ) : (
              <>
                <ShoppingCart className="w-4 h-4 stroke-[2.2]" />
                Tambah ke Keranjang
              </>
            )}
          </button>
        </div>
      </div>
    </div>
  );
};

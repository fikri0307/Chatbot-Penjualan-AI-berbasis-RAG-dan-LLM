import React, { useState } from 'react';
import {
  Check,
  Clock,
  Home,
  MessageSquareText,
  Package,
  Plus,
  ShoppingBag,
  Sparkles,
  Star,
  User,
} from 'lucide-react';
import { Produk, ScreenId, StatusPesanan } from '../../types/app';
import { formatRupiah } from '../../data/mockData';

export const MobileStatusBar: React.FC<{ light?: boolean }> = ({ light = false }) => {
  const colorClass = light ? 'text-white' : 'text-[#1F2A44]';
  return (
    <div className={`w-full px-6 pt-3 pb-1.5 flex items-center justify-between select-none shrink-0 ${colorClass}`}>
      <span className="text-[13px] font-bold tracking-tight">09:41</span>
      <div className="flex items-center gap-1.5">
        {/* Signal bars */}
        <svg width="15" height="11" viewBox="0 0 15 11" fill="currentColor">
          <rect x="0.5" y="7" width="2.5" height="3.5" rx="1" />
          <rect x="4.2" y="5" width="2.5" height="5.5" rx="1" />
          <rect x="7.9" y="2.8" width="2.5" height="7.7" rx="1" />
          <rect x="11.6" y="0.5" width="2.5" height="10" rx="1" />
        </svg>
        {/* Wifi */}
        <svg width="15" height="11" viewBox="0 0 15 11" fill="none" stroke="currentColor" strokeWidth="1.6" strokeLinecap="round">
          <path d="M1.5 3.8C4.8 1 10.2 1 13.5 3.8" />
          <path d="M4 6.5C6 4.8 9 4.8 11 6.5" />
          <circle cx="7.5" cy="9.2" r="1.1" fill="currentColor" stroke="none" />
        </svg>
        {/* Battery */}
        <div className="flex items-center">
          <div className="w-[21px] h-[11px] rounded-[3.5px] border border-current p-[1.5px] flex items-center">
            <div className="h-full w-[82%] bg-current rounded-[1.5px]" />
          </div>
          <div className="w-[1.5px] h-[4px] bg-current rounded-r ml-[1px]" />
        </div>
      </div>
    </div>
  );
};

interface AppButtonProps extends React.ButtonHTMLAttributes<HTMLButtonElement> {
  variant?: 'primary' | 'secondary' | 'amber' | 'outline' | 'ghost';
  size?: 'sm' | 'md' | 'lg';
  fullWidth?: boolean;
}

export const AppButton: React.FC<AppButtonProps> = ({
  variant = 'primary',
  size = 'md',
  fullWidth = false,
  className = '',
  children,
  ...props
}) => {
  const variants = {
    primary:
      'bg-[#2F80ED] hover:bg-[#236FD6] active:scale-[0.98] text-white shadow-blue-glow',
    secondary:
      'bg-[#EAF3FF] hover:bg-[#DCEBFC] active:scale-[0.98] text-[#2F80ED]',
    amber:
      'bg-[#FFB84D] hover:bg-[#F5AA3B] active:scale-[0.98] text-[#1F2A44] shadow-sm',
    outline:
      'bg-white border border-[#DCE6F5] hover:bg-[#F7FAFE] active:scale-[0.98] text-[#1F2A44]',
    ghost:
      'bg-transparent hover:bg-[#1F2A44]/5 text-[#6B7A99]',
  };

  const sizes = {
    sm: 'px-3 py-1.5 text-[12px] font-semibold rounded-[14px]',
    md: 'px-4 py-2.5 text-[14px] font-semibold rounded-[18px]',
    lg: 'px-5 py-3.5 text-[14px] font-bold rounded-[20px]',
  };

  return (
    <button
      className={`inline-flex items-center justify-center gap-2 transition-all duration-150 disabled:opacity-50 ${variants[variant]} ${sizes[size]} ${
        fullWidth ? 'w-full' : ''
      } ${className}`}
      {...props}
    >
      {children}
    </button>
  );
};

export const PromoBadge: React.FC<{ label: 'Terlaris' | 'Promo' }> = ({ label }) => (
  <span className="inline-flex items-center gap-1 px-2.5 py-0.5 rounded-full bg-[#FFB84D] text-[#1F2A44] text-[11px] font-bold tracking-tight shadow-xs">
    {label === 'Terlaris' && <Star className="w-2.5 h-2.5 fill-[#1F2A44]" />}
    {label}
  </span>
);

export const StatusChip: React.FC<{
  status: StatusPesanan | 'Berlangsung';
}> = ({ status }) => {
  const styles: Record<string, string> = {
    Diproses: 'bg-[#FFF4E0] text-[#B86E00] border-[#FFE1B0]',
    Dikirim: 'bg-[#EAF3FF] text-[#2F80ED] border-[#C9E0FC]',
    Berlangsung: 'bg-[#EAF3FF] text-[#2F80ED] border-[#C9E0FC]',
    Selesai: 'bg-[#E7F7EE] text-[#27AE60] border-[#BCE8CE]',
  };

  const dotColor: Record<string, string> = {
    Diproses: 'bg-[#FFB84D]',
    Dikirim: 'bg-[#2F80ED]',
    Berlangsung: 'bg-[#2F80ED]',
    Selesai: 'bg-[#27AE60]',
  };

  return (
    <span
      className={`inline-flex items-center gap-1.5 px-2.5 py-1 rounded-full text-[11px] font-semibold border ${styles[status]}`}
    >
      <span className={`w-1.5 h-1.5 rounded-full ${dotColor[status]}`} />
      {status}
    </span>
  );
};

export const ProductCard: React.FC<{
  produk: Produk;
  onSelect: (produk: Produk) => void;
  onAddToCart: (produk: Produk) => void;
}> = ({ produk, onSelect, onAddToCart }) => {
  const [justAdded, setJustAdded] = useState(false);

  const handleAdd = (e: React.MouseEvent) => {
    e.stopPropagation();
    onAddToCart(produk);
    setJustAdded(true);
    setTimeout(() => setJustAdded(false), 900);
  };

  const lowStock = produk.stok <= 10;

  return (
    <div
      onClick={() => onSelect(produk)}
      className="group bg-white rounded-[22px] p-2.5 shadow-soft border border-[#EEF3FA] flex flex-col justify-between cursor-pointer hover:-translate-y-0.5 transition-all duration-200"
    >
      <div>
        <div className="relative w-full h-[124px] rounded-[16px] overflow-hidden bg-[#F3F7FC]">
          <img
            src={produk.gambar}
            alt={produk.nama}
            className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300"
            loading="lazy"
          />
          {produk.badge && (
            <div className="absolute top-2 left-2">
              <PromoBadge label={produk.badge} />
            </div>
          )}
        </div>

        <div className="mt-2.5 px-0.5">
          <h3 className="text-[13px] font-semibold text-[#1F2A44] leading-[1.3] line-clamp-2 min-h-[34px]">
            {produk.nama}
          </h3>
          <div className="mt-1 flex items-center justify-between">
            <span
              className={`text-[11px] font-medium ${
                lowStock ? 'text-[#D97706]' : 'text-[#27AE60]'
              }`}
            >
              Stok: {produk.stok}
            </span>
            <span className="inline-flex items-center gap-0.5 text-[11px] text-[#6B7A99]">
              <Star className="w-3 h-3 fill-[#FFB84D] text-[#FFB84D]" />
              {produk.rating}
            </span>
          </div>
        </div>
      </div>

      <div className="mt-2 pt-1.5 px-0.5 flex items-center justify-between gap-1 border-t border-[#F2F6FC]">
        <div className="min-w-0">
          <p className="text-[14px] font-bold text-[#2F80ED] truncate">
            {formatRupiah(produk.harga)}
          </p>
          {produk.hargaCoret && (
            <p className="text-[10px] text-[#6B7A99] line-through leading-none">
              {formatRupiah(produk.hargaCoret)}
            </p>
          )}
        </div>
        <button
          type="button"
          onClick={handleAdd}
          aria-label={`Tambah ${produk.nama} ke keranjang`}
          className={`w-8 h-8 rounded-[12px] flex items-center justify-center shrink-0 transition-all ${
            justAdded
              ? 'bg-[#27AE60] text-white scale-105'
              : 'bg-[#2F80ED] hover:bg-[#1E64C8] text-white shadow-xs active:scale-95'
          }`}
        >
          {justAdded ? <Check className="w-4 h-4 stroke-[2.6]" /> : <Plus className="w-4 h-4 stroke-[2.6]" />}
        </button>
      </div>
    </div>
  );
};

export const FloatingBottomNav: React.FC<{
  activeScreen: ScreenId;
  onNavigate: (screen: ScreenId) => void;
  activeOrderCount?: number;
}> = ({ activeScreen, onNavigate, activeOrderCount = 0 }) => {
  const isHome = activeScreen === 'home' || activeScreen === 'product-detail';
  const isOrders = activeScreen === 'orders';
  const isChat = activeScreen === 'chatbot';
  const isHistory = activeScreen === 'chat-history';
  const isProfile = activeScreen === 'profile';

  return (
    <div className="absolute bottom-3.5 left-4 right-4 z-30 pointer-events-none">
      <nav
        aria-label="Navigasi Utama"
        className="pointer-events-auto bg-white/95 backdrop-blur-md rounded-[28px] px-3 py-2 shadow-float border border-[#E6EFFB] grid grid-cols-5 items-center"
      >
        {/* 1. Beranda */}
        <button
          type="button"
          onClick={() => onNavigate('home')}
          className={`flex flex-col items-center justify-center gap-0.5 py-1 rounded-[16px] transition-colors ${
            isHome ? 'text-[#2F80ED]' : 'text-[#6B7A99] hover:text-[#1F2A44]'
          }`}
        >
          <Home className={`w-[19px] h-[19px] ${isHome ? 'stroke-[2.5]' : 'stroke-[1.9]'}`} />
          <span className={`text-[10.5px] ${isHome ? 'font-bold' : 'font-medium'}`}>Beranda</span>
        </button>

        {/* 2. Pesanan */}
        <button
          type="button"
          onClick={() => onNavigate('orders')}
          className={`relative flex flex-col items-center justify-center gap-0.5 py-1 rounded-[16px] transition-colors ${
            isOrders ? 'text-[#2F80ED]' : 'text-[#6B7A99] hover:text-[#1F2A44]'
          }`}
        >
          <div className="relative">
            <Package className={`w-[19px] h-[19px] ${isOrders ? 'stroke-[2.5]' : 'stroke-[1.9]'}`} />
            {activeOrderCount > 0 && (
              <span className="absolute -top-1 -right-1.5 w-2 h-2 rounded-full bg-[#FFB84D] ring-2 ring-white" />
            )}
          </div>
          <span className={`text-[10.5px] ${isOrders ? 'font-bold' : 'font-medium'}`}>Pesanan</span>
        </button>

        {/* 3. Raised Central Circular "Chat AI" Button */}
        <div className="flex flex-col items-center justify-center -mt-6">
          <button
            type="button"
            onClick={() => onNavigate('chatbot')}
            className={`w-[54px] h-[54px] rounded-full bg-gradient-to-br from-[#4D97F7] to-[#2F80ED] text-white flex items-center justify-center shadow-blue-glow ring-4 ring-white transition-transform active:scale-95 ${
              isChat ? 'scale-105 ring-[#DCEBFC]' : 'hover:scale-105'
            }`}
            aria-label="Buka Chat AI"
          >
            <Sparkles className="w-6 h-6 stroke-[2.2]" />
          </button>
          <span
            className={`mt-1 text-[10.5px] ${
              isChat ? 'font-bold text-[#2F80ED]' : 'font-semibold text-[#1F2A44]'
            }`}
          >
            Chat AI
          </span>
        </div>

        {/* 4. Riwayat */}
        <button
          type="button"
          onClick={() => onNavigate('chat-history')}
          className={`flex flex-col items-center justify-center gap-0.5 py-1 rounded-[16px] transition-colors ${
            isHistory ? 'text-[#2F80ED]' : 'text-[#6B7A99] hover:text-[#1F2A44]'
          }`}
        >
          <Clock className={`w-[19px] h-[19px] ${isHistory ? 'stroke-[2.5]' : 'stroke-[1.9]'}`} />
          <span className={`text-[10.5px] ${isHistory ? 'font-bold' : 'font-medium'}`}>Riwayat</span>
        </button>

        {/* 5. Profil */}
        <button
          type="button"
          onClick={() => onNavigate('profile')}
          className={`flex flex-col items-center justify-center gap-0.5 py-1 rounded-[16px] transition-colors ${
            isProfile ? 'text-[#2F80ED]' : 'text-[#6B7A99] hover:text-[#1F2A44]'
          }`}
        >
          <User className={`w-[19px] h-[19px] ${isProfile ? 'stroke-[2.5]' : 'stroke-[1.9]'}`} />
          <span className={`text-[10.5px] ${isProfile ? 'font-bold' : 'font-medium'}`}>Profil</span>
        </button>
      </nav>
    </div>
  );
};

export const CartHeaderButton: React.FC<{
  count: number;
  onClick: () => void;
}> = ({ count, onClick }) => (
  <button
    type="button"
    onClick={onClick}
    aria-label="Keranjang Belanja"
    className="relative w-10 h-10 rounded-full bg-white/95 shadow-soft border border-white flex items-center justify-center text-[#1F2A44] hover:bg-white active:scale-95 transition-all"
  >
    <ShoppingBag className="w-[19px] h-[19px] stroke-[2.1]" />
    {count > 0 && (
      <span className="absolute -top-1 -right-1 min-w-[19px] h-[19px] px-1 rounded-full bg-[#FFB84D] text-[#1F2A44] text-[10.5px] font-extrabold flex items-center justify-center ring-2 ring-white">
        {count}
      </span>
    )}
  </button>
);

export const ChatbotOrderTag: React.FC = () => (
  <span className="inline-flex items-center gap-1 px-2 py-0.5 rounded-full bg-[#EAF3FF] text-[#2F80ED] text-[10.5px] font-semibold">
    <MessageSquareText className="w-3 h-3" />
    Dibuat lewat chatbot
  </span>
);

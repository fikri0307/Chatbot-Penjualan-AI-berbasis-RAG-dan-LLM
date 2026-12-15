import React, { useState } from 'react';
import {
  ArrowLeft,
  CreditCard,
  MapPin,
  Minus,
  PackageCheck,
  Plus,
  ShoppingBag,
  Sparkles,
  Trash2,
  Truck,
} from 'lucide-react';
import { CartItem, Pesanan, Produk } from '../../types/app';
import { formatRupiah } from '../../data/mockData';
import { OrderSuccessIllustration } from '../Mascot';
import { AppButton, ChatbotOrderTag } from '../ui/Primitives';

interface CartCheckoutScreenProps {
  userName: string;
  cart: CartItem[];
  produkList: Produk[];
  createdOrder: Pesanan | null;
  onBack: () => void;
  onUpdateQty: (produkId: string, delta: number) => void;
  onRemoveItem: (produkId: string) => void;
  onCreateOrder: (options: { kurir: string; ongkir: number; pembayaran: string }) => void;
  onViewCreatedOrder: (order: Pesanan) => void;
  onContinueShopping: () => void;
}

export const CartCheckoutScreen: React.FC<CartCheckoutScreenProps> = ({
  userName,
  cart,
  produkList,
  createdOrder,
  onBack,
  onUpdateQty,
  onRemoveItem,
  onCreateOrder,
  onViewCreatedOrder,
  onContinueShopping,
}) => {
  const [kurirMode, setKurirMode] = useState<'reguler' | 'instan'>('reguler');
  const [pembayaran, setPembayaran] = useState<'QRIS Instan' | 'BCA Virtual Account'>('QRIS Instan');

  // Order Success View
  if (createdOrder) {
    return (
      <div className="flex-1 flex flex-col items-center justify-between px-6 pt-8 pb-7 text-center overflow-y-auto no-scrollbar">
        <div className="w-full flex flex-col items-center mt-2">
          <OrderSuccessIllustration />
          <span className="mt-2 px-3 py-1 rounded-full bg-[#E7F7EE] text-[#27AE60] text-[12px] font-bold">
            Pembayaran Terkonfirmasi
          </span>
          <h1 className="mt-3 text-[21px] font-extrabold text-[#1F2A44]">
            Pesanan Berhasil Dibuat!
          </h1>
          <p className="mt-1.5 text-[13px] text-[#6B7A99] leading-relaxed max-w-[270px]">
            Terima kasih {userName}! Pesananmu sedang disiapkan gudang dan segera dikirim.
          </p>

          {/* Order Number & Summary Card */}
          <div className="mt-5 w-full bg-white rounded-[24px] p-4 shadow-soft border border-[#E7EFFA] text-left space-y-2.5">
            <div className="flex items-center justify-between pb-2.5 border-b border-[#F0F4FA]">
              <span className="text-[12px] text-[#6B7A99]">Nomor Pesanan</span>
              <span className="text-[13.5px] font-extrabold text-[#2F80ED]">
                #{createdOrder.id}
              </span>
            </div>
            <div className="flex items-center justify-between">
              <span className="text-[12px] text-[#6B7A99]">Jumlah Produk</span>
              <span className="text-[12.5px] font-semibold text-[#1F2A44]">
                {createdOrder.items.reduce((s, i) => s + i.qty, 0)} item
              </span>
            </div>
            <div className="flex items-center justify-between">
              <span className="text-[12px] text-[#6B7A99]">Metode Bayar</span>
              <span className="text-[12.5px] font-semibold text-[#1F2A44]">
                {createdOrder.metodePembayaran}
              </span>
            </div>
            <div className="flex items-center justify-between pt-2 border-t border-[#F0F4FA]">
              <span className="text-[13px] font-semibold text-[#1F2A44]">Total Bayar</span>
              <span className="text-[16px] font-extrabold text-[#27AE60]">
                {formatRupiah(createdOrder.total)}
              </span>
            </div>
            {createdOrder.dibuatLewatChatbot && (
              <div className="pt-1">
                <ChatbotOrderTag />
              </div>
            )}
          </div>
        </div>

        <div className="w-full space-y-2.5 mt-6">
          <AppButton
            variant="primary"
            size="lg"
            fullWidth
            onClick={() => onViewCreatedOrder(createdOrder)}
          >
            <PackageCheck className="w-4 h-4" />
            Lihat Status Pesanan
          </AppButton>
          <AppButton
            variant="secondary"
            size="lg"
            fullWidth
            onClick={onContinueShopping}
          >
            Kembali ke Beranda
          </AppButton>
        </div>
      </div>
    );
  }

  const detailedItems = cart
    .map((ci) => {
      const produk = produkList.find((p) => p.id === ci.produkId);
      if (!produk) return null;
      return {
        ...ci,
        produk,
        subtotal: produk.harga * ci.qty,
      };
    })
    .filter((x): x is NonNullable<typeof x> => x !== null);

  const subtotalProduk = detailedItems.reduce((acc, item) => acc + item.subtotal, 0);
  const ongkir = detailedItems.length === 0 ? 0 : kurirMode === 'reguler' ? 0 : 18000;
  const diskonPromo = subtotalProduk >= 400000 ? 20000 : 0;
  const totalBayar = Math.max(0, subtotalProduk + ongkir - diskonPromo);
  const hasChatbotItem = detailedItems.some((i) => i.viaChatbot);

  return (
    <div className="flex-1 flex flex-col min-h-0 relative">
      {/* Header */}
      <header className="px-5 pt-2 pb-2.5 flex items-center justify-between shrink-0">
        <button
          type="button"
          onClick={onBack}
          aria-label="Kembali"
          className="w-10 h-10 rounded-full bg-white/95 shadow-soft flex items-center justify-center text-[#1F2A44]"
        >
          <ArrowLeft className="w-5 h-5" />
        </button>
        <h1 className="text-[17px] font-bold text-[#1F2A44]">Keranjang & Checkout</h1>
        <div className="w-10 text-right text-[12px] font-bold text-[#2F80ED]">
          {detailedItems.reduce((a, b) => a + b.qty, 0)} item
        </div>
      </header>

      {detailedItems.length === 0 ? (
        <div className="flex-1 flex flex-col items-center justify-center px-6 text-center pb-16">
          <div className="w-20 h-20 rounded-full bg-white shadow-soft flex items-center justify-center text-[#2F80ED]">
            <ShoppingBag className="w-9 h-9" />
          </div>
          <h2 className="mt-4 text-[17px] font-bold text-[#1F2A44]">Keranjang Masih Kosong</h2>
          <p className="mt-1.5 text-[13px] text-[#6B7A99] max-w-[240px]">
            Jelajahi produk pilihan atau minta rekomendasi asisten AI kami.
          </p>
          <AppButton variant="primary" size="md" className="mt-5" onClick={onContinueShopping}>
            Mulai Belanja
          </AppButton>
        </div>
      ) : (
        <>
          <div className="flex-1 overflow-y-auto no-scrollbar px-5 pb-32 space-y-3.5">
            {/* Shipping Address Card */}
            <section className="bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA]">
              <div className="flex items-center justify-between">
                <div className="flex items-center gap-2 text-[#1F2A44]">
                  <div className="w-7 h-7 rounded-[10px] bg-[#EAF3FF] text-[#2F80ED] flex items-center justify-center">
                    <MapPin className="w-4 h-4" />
                  </div>
                  <h2 className="text-[13.5px] font-bold">Alamat Pengiriman</h2>
                </div>
                <span className="px-2.5 py-0.5 rounded-full bg-[#F3F7FD] text-[#2F80ED] text-[10.5px] font-semibold">
                  Utama
                </span>
              </div>
              <p className="mt-2 text-[13px] font-semibold text-[#1F2A44]">
                {userName} · 0812-8890-4421
              </p>
              <p className="mt-0.5 text-[12px] text-[#6B7A99] leading-relaxed">
                Jl. Kemang Raya No. 42, Mampang Prapatan, Jakarta Selatan 12730
              </p>

              {/* Courier Option Pills */}
              <div className="mt-3 pt-2.5 border-t border-[#F0F4FA] grid grid-cols-2 gap-2">
                <button
                  type="button"
                  onClick={() => setKurirMode('reguler')}
                  className={`p-2 rounded-[14px] border text-left transition-all ${
                    kurirMode === 'reguler'
                      ? 'border-[#2F80ED] bg-[#F3F8FF]'
                      : 'border-[#E8EFFA] bg-white'
                  }`}
                >
                  <div className="flex items-center gap-1 text-[11.5px] font-bold text-[#1F2A44]">
                    <Truck className="w-3.5 h-3.5 text-[#2F80ED]" />
                    Reguler
                  </div>
                  <p className="text-[10.5px] text-[#27AE60] font-semibold mt-0.5">
                    Gratis Ongkir
                  </p>
                </button>
                <button
                  type="button"
                  onClick={() => setKurirMode('instan')}
                  className={`p-2 rounded-[14px] border text-left transition-all ${
                    kurirMode === 'instan'
                      ? 'border-[#2F80ED] bg-[#F3F8FF]'
                      : 'border-[#E8EFFA] bg-white'
                  }`}
                >
                  <div className="flex items-center gap-1 text-[11.5px] font-bold text-[#1F2A44]">
                    <Truck className="w-3.5 h-3.5 text-[#FFB84D]" />
                    Instan 3 Jam
                  </div>
                  <p className="text-[10.5px] text-[#6B7A99] font-medium mt-0.5">Rp 18.000</p>
                </button>
              </div>
            </section>

            {/* Cart Items List (detail_pesanan) */}
            <section className="bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA]">
              <div className="flex items-center justify-between mb-3">
                <h2 className="text-[14px] font-bold text-[#1F2A44]">Daftar Produk</h2>
                {hasChatbotItem && (
                  <span className="inline-flex items-center gap-1 text-[10.5px] font-semibold text-[#2F80ED]">
                    <Sparkles className="w-3 h-3" />
                    Termasuk item Chat AI
                  </span>
                )}
              </div>

              <div className="space-y-3.5">
                {detailedItems.map(({ produk, qty, subtotal, viaChatbot }) => (
                  <div
                    key={produk.id}
                    className="pb-3.5 last:pb-0 border-b last:border-b-0 border-[#F1F5FB]"
                  >
                    <div className="flex gap-3">
                      <img
                        src={produk.gambar}
                        alt={produk.nama}
                        className="w-16 h-16 rounded-[16px] object-cover bg-[#F3F7FC] shrink-0"
                      />
                      <div className="flex-1 min-w-0">
                        <div className="flex items-start justify-between gap-1">
                          <h3 className="text-[13px] font-bold text-[#1F2A44] leading-snug line-clamp-2">
                            {produk.nama}
                          </h3>
                          <button
                            type="button"
                            onClick={() => onRemoveItem(produk.id)}
                            aria-label={`Hapus ${produk.nama}`}
                            className="p-1 text-[#6B7A99] hover:text-[#E53935] shrink-0"
                          >
                            <Trash2 className="w-3.5 h-3.5" />
                          </button>
                        </div>
                        <p className="text-[11.5px] text-[#6B7A99] mt-0.5">
                          {formatRupiah(produk.harga)} / unit
                        </p>
                        {viaChatbot && (
                          <span className="mt-1 inline-flex items-center gap-1 px-2 py-0.5 rounded-full bg-[#EAF3FF] text-[#2F80ED] text-[10px] font-semibold">
                            Dari rekomendasi Chat AI
                          </span>
                        )}
                      </div>
                    </div>

                    <div className="mt-2.5 flex items-center justify-between">
                      {/* Quantity Stepper */}
                      <div className="h-8 px-1.5 rounded-[12px] bg-[#F3F7FD] border border-[#E2ECF9] inline-flex items-center gap-2">
                        <button
                          type="button"
                          onClick={() => onUpdateQty(produk.id, -1)}
                          className="w-6 h-6 rounded-[8px] bg-white text-[#1F2A44] flex items-center justify-center shadow-2xs active:scale-95"
                          aria-label="Kurangi"
                        >
                          <Minus className="w-3 h-3" />
                        </button>
                        <span className="w-4 text-center text-[12.5px] font-bold text-[#1F2A44]">
                          {qty}
                        </span>
                        <button
                          type="button"
                          onClick={() => onUpdateQty(produk.id, 1)}
                          className="w-6 h-6 rounded-[8px] bg-white text-[#1F2A44] flex items-center justify-center shadow-2xs active:scale-95"
                          aria-label="Tambah"
                        >
                          <Plus className="w-3 h-3" />
                        </button>
                      </div>

                      {/* Subtotal */}
                      <div className="text-right">
                        <span className="text-[11px] text-[#6B7A99] mr-1.5">Subtotal:</span>
                        <span className="text-[13.5px] font-extrabold text-[#2F80ED]">
                          {formatRupiah(subtotal)}
                        </span>
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            </section>

            {/* Payment Method */}
            <section className="bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA]">
              <div className="flex items-center gap-2 text-[#1F2A44] mb-2.5">
                <CreditCard className="w-4 h-4 text-[#2F80ED]" />
                <h2 className="text-[13.5px] font-bold">Metode Pembayaran</h2>
              </div>
              <div className="grid grid-cols-2 gap-2">
                {(['QRIS Instan', 'BCA Virtual Account'] as const).map((metode) => (
                  <button
                    key={metode}
                    type="button"
                    onClick={() => setPembayaran(metode)}
                    className={`px-3 py-2 rounded-[14px] text-[12px] font-semibold border transition-all ${
                      pembayaran === metode
                        ? 'border-[#2F80ED] bg-[#EAF3FF] text-[#2F80ED]'
                        : 'border-[#E8EFFA] text-[#6B7A99]'
                    }`}
                  >
                    {metode}
                  </button>
                ))}
              </div>
            </section>

            {/* Order Summary Card */}
            <section className="bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA] space-y-2 text-[12.5px]">
              <h2 className="text-[14px] font-bold text-[#1F2A44] mb-1">Ringkasan Pesanan</h2>
              <div className="flex justify-between text-[#6B7A99]">
                <span>Subtotal Produk</span>
                <span className="font-semibold text-[#1F2A44]">{formatRupiah(subtotalProduk)}</span>
              </div>
              <div className="flex justify-between text-[#6B7A99]">
                <span>Ongkos Kirim</span>
                <span className="font-semibold text-[#27AE60]">
                  {ongkir === 0 ? 'Gratis' : formatRupiah(ongkir)}
                </span>
              </div>
              {diskonPromo > 0 && (
                <div className="flex justify-between text-[#27AE60]">
                  <span>Diskon Promo Belanja</span>
                  <span className="font-semibold">-{formatRupiah(diskonPromo)}</span>
                </div>
              )}
              <div className="pt-2.5 border-t border-[#EEF3FA] flex items-center justify-between">
                <span className="text-[14px] font-bold text-[#1F2A44]">Total Pembayaran</span>
                <span className="text-[17px] font-extrabold text-[#2F80ED]">
                  {formatRupiah(totalBayar)}
                </span>
              </div>
            </section>
          </div>

          {/* Sticky Bottom Checkout CTA */}
          <div className="absolute bottom-0 left-0 right-0 bg-white/95 backdrop-blur-md px-5 pt-3 pb-5 border-t border-[#E6EFFB] shadow-float z-20 flex items-center justify-between gap-3">
            <div>
              <p className="text-[11px] text-[#6B7A99]">Total Tagihan</p>
              <p className="text-[17px] font-extrabold text-[#1F2A44]">
                {formatRupiah(totalBayar)}
              </p>
            </div>
            <AppButton
              variant="primary"
              size="lg"
              className="px-6"
              onClick={() =>
                onCreateOrder({
                  kurir:
                    kurirMode === 'reguler'
                      ? 'SapaExpress Reguler (Gratis Ongkir)'
                      : 'Kurir Instan 3 Jam',
                  ongkir,
                  pembayaran,
                })
              }
            >
              Buat Pesanan
            </AppButton>
          </div>
        </>
      )}
    </div>
  );
};

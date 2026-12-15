import React, { useState } from 'react';
import {
  ArrowLeft,
  CheckCircle2,
  ChevronRight,
  Circle,
  MapPin,
  Package,
  Sparkles,
} from 'lucide-react';
import { Pesanan, StatusPesanan } from '../../types/app';
import { formatRupiah } from '../../data/mockData';
import { ChatbotOrderTag, StatusChip } from '../ui/Primitives';

const ORDER_TABS: Array<'Semua' | StatusPesanan> = [
  'Semua',
  'Diproses',
  'Dikirim',
  'Selesai',
];

interface OrderHistoryScreenProps {
  pesananList: Pesanan[];
  selectedOrder: Pesanan | null;
  onSelectOrder: (order: Pesanan | null) => void;
  onAskOrderStatusInChat: (order: Pesanan) => void;
}

export const OrderHistoryScreen: React.FC<OrderHistoryScreenProps> = ({
  pesananList,
  selectedOrder,
  onSelectOrder,
  onAskOrderStatusInChat,
}) => {
  const [activeTab, setActiveTab] = useState<'Semua' | StatusPesanan>('Semua');

  // Detail View for a single order with items + status timeline
  if (selectedOrder) {
    return (
      <div className="flex-1 flex flex-col min-h-0">
        <header className="px-5 pt-2 pb-2.5 flex items-center justify-between shrink-0">
          <button
            type="button"
            onClick={() => onSelectOrder(null)}
            aria-label="Kembali ke daftar pesanan"
            className="w-10 h-10 rounded-full bg-white/95 shadow-soft flex items-center justify-center text-[#1F2A44]"
          >
            <ArrowLeft className="w-5 h-5" />
          </button>
          <h1 className="text-[16.5px] font-bold text-[#1F2A44]">Detail Pesanan</h1>
          <div className="w-10" />
        </header>

        <div className="flex-1 overflow-y-auto no-scrollbar px-5 pb-28 space-y-3.5">
          {/* Order Header Summary */}
          <div className="bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA]">
            <div className="flex items-center justify-between gap-2">
              <div>
                <p className="text-[11.5px] text-[#6B7A99]">{selectedOrder.tanggal}</p>
                <h2 className="text-[15px] font-extrabold text-[#1F2A44]">
                  #{selectedOrder.id}
                </h2>
              </div>
              <StatusChip status={selectedOrder.status} />
            </div>
            {selectedOrder.dibuatLewatChatbot && (
              <div className="mt-2.5">
                <ChatbotOrderTag />
              </div>
            )}
          </div>

          {/* Status Timeline */}
          <div className="bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA]">
            <h3 className="text-[14px] font-bold text-[#1F2A44] mb-3">
              Timeline Status Pesanan
            </h3>
            <div className="space-y-0">
              {selectedOrder.timeline.map((step, idx) => {
                const isLast = idx === selectedOrder.timeline.length - 1;
                return (
                  <div key={step.judul} className="flex gap-3">
                    <div className="flex flex-col items-center">
                      {step.selesai ? (
                        <CheckCircle2
                          className={`w-5 h-5 shrink-0 ${
                            step.aktif ? 'text-[#2F80ED]' : 'text-[#27AE60]'
                          }`}
                        />
                      ) : (
                        <Circle className="w-5 h-5 text-[#CBD6E8] shrink-0" />
                      )}
                      {!isLast && (
                        <div
                          className={`w-[2px] flex-1 my-1 min-h-[26px] ${
                            step.selesai ? 'bg-[#BFE5CE]' : 'bg-[#E6EEF8]'
                          }`}
                        />
                      )}
                    </div>
                    <div className="pb-3.5 flex-1">
                      <div className="flex items-center justify-between gap-2">
                        <p
                          className={`text-[13px] font-bold ${
                            step.selesai ? 'text-[#1F2A44]' : 'text-[#6B7A99]'
                          }`}
                        >
                          {step.judul}
                        </p>
                        <span className="text-[10.5px] text-[#6B7A99] shrink-0">
                          {step.waktu}
                        </span>
                      </div>
                      <p className="mt-0.5 text-[11.5px] text-[#6B7A99] leading-relaxed">
                        {step.keterangan}
                      </p>
                    </div>
                  </div>
                );
              })}
            </div>
          </div>

          {/* Purchased Items */}
          <div className="bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA]">
            <h3 className="text-[14px] font-bold text-[#1F2A44] mb-3">
              Rincian Produk ({selectedOrder.items.reduce((s, i) => s + i.qty, 0)} item)
            </h3>
            <div className="space-y-3">
              {selectedOrder.items.map((item) => (
                <div key={item.produkId} className="flex items-center gap-3">
                  <img
                    src={item.gambar}
                    alt={item.namaProduk}
                    className="w-13 h-13 rounded-[14px] object-cover bg-[#F3F7FC] shrink-0"
                  />
                  <div className="flex-1 min-w-0">
                    <p className="text-[13px] font-semibold text-[#1F2A44] truncate">
                      {item.namaProduk}
                    </p>
                    <p className="text-[11.5px] text-[#6B7A99]">
                      {item.qty} x {formatRupiah(item.hargaSatuan)}
                    </p>
                  </div>
                  <span className="text-[13px] font-bold text-[#1F2A44]">
                    {formatRupiah(item.subtotal)}
                  </span>
                </div>
              ))}
            </div>

            <div className="mt-3.5 pt-3 border-t border-[#EEF3FA] space-y-1.5 text-[12px]">
              <div className="flex justify-between text-[#6B7A99]">
                <span>Kurir</span>
                <span className="font-medium text-[#1F2A44]">{selectedOrder.kurir}</span>
              </div>
              <div className="flex justify-between text-[#6B7A99]">
                <span>Pembayaran</span>
                <span className="font-medium text-[#1F2A44]">
                  {selectedOrder.metodePembayaran}
                </span>
              </div>
              <div className="flex justify-between pt-1.5 border-t border-[#F2F6FC]">
                <span className="text-[13.5px] font-bold text-[#1F2A44]">Total Pesanan</span>
                <span className="text-[15px] font-extrabold text-[#2F80ED]">
                  {formatRupiah(selectedOrder.total)}
                </span>
              </div>
            </div>
          </div>

          {/* Shipping Address */}
          <div className="bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA]">
            <div className="flex items-center gap-1.5 text-[13px] font-bold text-[#1F2A44]">
              <MapPin className="w-4 h-4 text-[#2F80ED]" />
              Alamat Tujuan
            </div>
            <p className="mt-1.5 text-[12px] text-[#6B7A99] leading-relaxed">
              {selectedOrder.alamat}
            </p>
          </div>

          <button
            type="button"
            onClick={() => onAskOrderStatusInChat(selectedOrder)}
            className="w-full py-3 px-4 rounded-[20px] bg-[#EAF3FF] hover:bg-[#DCEBFC] text-[#2F80ED] text-[13px] font-bold flex items-center justify-center gap-2 transition-colors"
          >
            <Sparkles className="w-4 h-4" />
            Tanya Detail Pengiriman via Chat AI
          </button>
        </div>
      </div>
    );
  }

  const filteredOrders = pesananList.filter((o) =>
    activeTab === 'Semua' ? true : o.status === activeTab
  );

  return (
    <div className="flex-1 overflow-y-auto no-scrollbar pb-28">
      <header className="px-5 pt-2 pb-3">
        <h1 className="text-[20px] font-bold text-[#1F2A44]">Riwayat Pesanan</h1>
        <p className="text-[12px] text-[#6B7A99]">
          Pantau status pengiriman & riwayat belanja kamu
        </p>
      </header>

      {/* Tabs: Semua, Diproses, Dikirim, Selesai */}
      <div className="px-5 flex items-center gap-2 overflow-x-auto no-scrollbar pb-1">
        {ORDER_TABS.map((tab) => {
          const active = activeTab === tab;
          return (
            <button
              key={tab}
              type="button"
              onClick={() => setActiveTab(tab)}
              className={`px-3.5 py-1.5 rounded-full text-[12.5px] whitespace-nowrap transition-all ${
                active
                  ? 'bg-[#2F80ED] text-white font-semibold shadow-2xs'
                  : 'bg-white text-[#6B7A99] font-medium border border-[#E6EEF8]'
              }`}
            >
              {tab}
            </button>
          );
        })}
      </div>

      {/* Order Cards */}
      <div className="px-5 mt-4 space-y-3">
        {filteredOrders.length === 0 ? (
          <div className="bg-white rounded-[24px] p-8 text-center shadow-soft border border-[#EEF3FA]">
            <Package className="w-10 h-10 text-[#8FB8E8] mx-auto" />
            <p className="mt-3 text-[14px] font-bold text-[#1F2A44]">
              Belum ada pesanan &ldquo;{activeTab}&rdquo;
            </p>
            <p className="mt-1 text-[12px] text-[#6B7A99]">
              Pesanan pada kategori status ini akan tampil di sini.
            </p>
          </div>
        ) : (
          filteredOrders.map((order) => {
            const itemCount = order.items.reduce((acc, i) => acc + i.qty, 0);
            const firstItem = order.items[0];

            return (
              <button
                key={order.id}
                type="button"
                onClick={() => onSelectOrder(order)}
                className="w-full text-left bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA] hover:border-[#CFE2FC] active:scale-[0.99] transition-all"
              >
                <div className="flex items-center justify-between gap-2">
                  <div>
                    <p className="text-[13px] font-extrabold text-[#1F2A44]">#{order.id}</p>
                    <p className="text-[11px] text-[#6B7A99]">{order.tanggal}</p>
                  </div>
                  <StatusChip status={order.status} />
                </div>

                {order.dibuatLewatChatbot && (
                  <div className="mt-2">
                    <ChatbotOrderTag />
                  </div>
                )}

                {firstItem && (
                  <div className="mt-3 p-2.5 rounded-[16px] bg-[#F7FAFE] flex items-center gap-3">
                    <img
                      src={firstItem.gambar}
                      alt={firstItem.namaProduk}
                      className="w-12 h-12 rounded-[12px] object-cover bg-white shrink-0"
                    />
                    <div className="min-w-0 flex-1">
                      <p className="text-[12.5px] font-bold text-[#1F2A44] truncate">
                        {firstItem.namaProduk}
                      </p>
                      <p className="text-[11.5px] text-[#6B7A99]">
                        {itemCount} barang
                        {order.items.length > 1
                          ? ` (+${order.items.length - 1} produk lainnya)`
                          : ''}
                      </p>
                    </div>
                  </div>
                )}

                <div className="mt-3 pt-2.5 border-t border-[#F0F4FA] flex items-center justify-between">
                  <div>
                    <span className="text-[11px] text-[#6B7A99] block">Total Belanja</span>
                    <span className="text-[14.5px] font-extrabold text-[#2F80ED]">
                      {formatRupiah(order.total)}
                    </span>
                  </div>
                  <span className="text-[12px] font-semibold text-[#2F80ED] inline-flex items-center gap-0.5">
                    Lihat Detail
                    <ChevronRight className="w-4 h-4" />
                  </span>
                </div>
              </button>
            );
          })
        )}
      </div>
    </div>
  );
};

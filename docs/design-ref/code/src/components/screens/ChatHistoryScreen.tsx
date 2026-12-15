import React, { useState } from 'react';
import { ChevronRight, MessageSquarePlus, Search, Sparkles, X } from 'lucide-react';
import { Percakapan } from '../../types/app';
import { EmptyChatIllustration, SapaBotMascot } from '../Mascot';
import { StatusChip } from '../ui/Primitives';

interface ChatHistoryScreenProps {
  percakapanList: Percakapan[];
  onSelectPercakapan: (id: string) => void;
  onStartNewChat: () => void;
}

export const ChatHistoryScreen: React.FC<ChatHistoryScreenProps> = ({
  percakapanList,
  onSelectPercakapan,
  onStartNewChat,
}) => {
  const [query, setQuery] = useState('');
  const [statusFilter, setStatusFilter] = useState<'Semua' | 'Berlangsung' | 'Selesai' | 'Kosong'>('Semua');

  const filtered =
    statusFilter === 'Kosong'
      ? []
      : percakapanList.filter((item) => {
          const matchStatus = statusFilter === 'Semua' || item.status === statusFilter;
          const q = query.trim().toLowerCase();
          const firstMsg = item.pesan[0]?.teks || '';
          const lastMsg = item.pesan[item.pesan.length - 1]?.teks || '';
          const matchQuery =
            !q ||
            item.judul.toLowerCase().includes(q) ||
            firstMsg.toLowerCase().includes(q) ||
            lastMsg.toLowerCase().includes(q);
          return matchStatus && matchQuery;
        });

  return (
    <div className="flex-1 overflow-y-auto no-scrollbar pb-28">
      {/* Header */}
      <header className="px-5 pt-2 pb-3 flex items-center justify-between">
        <div>
          <h1 className="text-[20px] font-bold text-[#1F2A44]">Riwayat Percakapan</h1>
          <p className="text-[12px] text-[#6B7A99]">
            Arsip konsultasi asisten belanja AI kamu
          </p>
        </div>
        <button
          type="button"
          onClick={onStartNewChat}
          className="w-10 h-10 rounded-full bg-[#2F80ED] text-white shadow-blue-glow flex items-center justify-center active:scale-95 transition-transform"
          aria-label="Mulai percakapan baru"
        >
          <MessageSquarePlus className="w-[19px] h-[19px]" />
        </button>
      </header>

      {/* Search Bar */}
      <div className="px-5">
        <div className="bg-white rounded-[20px] px-3.5 py-2.5 shadow-soft border border-white flex items-center gap-2.5">
          <Search className="w-4 h-4 text-[#6B7A99] shrink-0" />
          <input
            type="text"
            value={query}
            onChange={(e) => setQuery(e.target.value)}
            placeholder="Cari riwayat percakapan..."
            className="w-full bg-transparent text-[13.5px] text-[#1F2A44] placeholder:text-[#6B7A99] focus:outline-none"
          />
          {query && (
            <button
              type="button"
              onClick={() => setQuery('')}
              className="text-[#6B7A99] hover:text-[#1F2A44]"
              aria-label="Bersihkan pencarian"
            >
              <X className="w-4 h-4" />
            </button>
          )}
        </div>
      </div>

      {/* Filter Chips (including quick Empty-State preview chip) */}
      <div className="px-5 mt-3.5 flex items-center gap-2 overflow-x-auto no-scrollbar">
        {(['Semua', 'Berlangsung', 'Selesai', 'Kosong'] as const).map((tab) => {
          const active = statusFilter === tab;
          return (
            <button
              key={tab}
              type="button"
              onClick={() => setStatusFilter(tab)}
              className={`px-3.5 py-1.5 rounded-full text-[12px] whitespace-nowrap transition-all ${
                active
                  ? 'bg-[#2F80ED] text-white font-semibold shadow-2xs'
                  : 'bg-white text-[#6B7A99] font-medium border border-[#E6EEF8]'
              }`}
            >
              {tab === 'Kosong' ? 'Contoh Kosong' : tab}
            </button>
          );
        })}
      </div>

      {/* Conversation List or Empty State */}
      <div className="px-5 mt-4 space-y-3">
        {filtered.length === 0 ? (
          <div className="bg-white rounded-[26px] px-6 py-8 shadow-soft border border-[#EEF3FA] flex flex-col items-center text-center">
            <EmptyChatIllustration />
            <h2 className="mt-3 text-[16px] font-bold text-[#1F2A44]">
              Belum Ada Percakapan
            </h2>
            <p className="mt-1.5 text-[12.5px] text-[#6B7A99] leading-relaxed max-w-[240px]">
              {query
                ? `Tidak ada riwayat chat dengan kata kunci "${query}".`
                : 'Yuk mulai ngobrol dengan asisten AI untuk cari rekomendasi produk terbaik!'}
            </p>
            <button
              type="button"
              onClick={() => {
                setQuery('');
                setStatusFilter('Semua');
                onStartNewChat();
              }}
              className="mt-4 px-4 py-2.5 rounded-[18px] bg-[#2F80ED] text-white text-[13px] font-bold inline-flex items-center gap-1.5 shadow-blue-glow active:scale-95 transition-transform"
            >
              <Sparkles className="w-4 h-4" />
              Mulai Chat Sekarang
            </button>
          </div>
        ) : (
          filtered.map((conv) => {
            const firstPreview =
              conv.pesan.find((m) => m.pengirim === 'user')?.teks ||
              conv.pesan[0]?.teks ||
              '';

            return (
              <button
                key={conv.id}
                type="button"
                onClick={() => onSelectPercakapan(conv.id)}
                className="w-full text-left bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA] hover:border-[#CFE2FC] active:scale-[0.99] transition-all"
              >
                <div className="flex items-start justify-between gap-2">
                  <div className="flex items-center gap-2.5 min-w-0">
                    <div className="w-10 h-10 rounded-[15px] bg-[#EAF3FF] flex items-center justify-center shrink-0">
                      <SapaBotMascot size="xs" />
                    </div>
                    <div className="min-w-0">
                      <p className="text-[11px] text-[#6B7A99] font-medium">
                        {conv.tanggal} · #{conv.id}
                      </p>
                      <h3 className="text-[14px] font-bold text-[#1F2A44] truncate">
                        {conv.judul}
                      </h3>
                    </div>
                  </div>
                  <StatusChip status={conv.status} />
                </div>

                <p className="mt-2.5 text-[12.5px] text-[#6B7A99] line-clamp-2 leading-relaxed bg-[#F7FAFE] px-3 py-2 rounded-[14px]">
                  &ldquo;{firstPreview}&rdquo;
                </p>

                <div className="mt-2.5 flex items-center justify-between text-[11.5px]">
                  <span className="text-[#6B7A99]">
                    {conv.pesan.length} pesan · Update {conv.waktuTerakhir}
                  </span>
                  <span className="font-semibold text-[#2F80ED] inline-flex items-center gap-0.5">
                    Buka Chat
                    <ChevronRight className="w-3.5 h-3.5" />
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

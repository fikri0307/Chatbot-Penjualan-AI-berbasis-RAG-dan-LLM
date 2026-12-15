import React, { useEffect, useRef, useState } from 'react';
import {
  ArrowLeft,
  BookOpen,
  Check,
  ChevronDown,
  ChevronUp,
  Eye,
  MessageSquarePlus,
  Send,
  ShoppingBag,
  ThumbsDown,
  ThumbsUp,
} from 'lucide-react';
import { Percakapan, PesanChat, Produk } from '../../types/app';
import { formatRupiah } from '../../data/mockData';
import { SapaBotMascot } from '../Mascot';

const QUICK_REPLIES = [
  'Rekomendasi produk',
  'Cek stok',
  'Cara pemesanan',
  'Status pesanan',
];

interface ChatbotScreenProps {
  percakapan: Percakapan;
  produkList: Produk[];
  isTyping: boolean;
  onBack: () => void;
  onNewConversation: () => void;
  onSendMessage: (text: string) => void;
  onFeedback: (pesanId: string, vote: 'up' | 'down') => void;
  onViewProduct: (produk: Produk) => void;
  onOrderProductFromChat: (produk: Produk) => void;
}

export const ChatbotScreen: React.FC<ChatbotScreenProps> = ({
  percakapan,
  produkList,
  isTyping,
  onBack,
  onNewConversation,
  onSendMessage,
  onFeedback,
  onViewProduct,
  onOrderProductFromChat,
}) => {
  const [inputText, setInputText] = useState('');
  // Expand the latest RAG citation by default so reviewers immediately see how RAG works, while keeping all chips collapsible
  const [openRagIds, setOpenRagIds] = useState<Record<string, boolean>>({
    'msg-3': true,
  });
  const [orderedFlashId, setOrderedFlashId] = useState<string | null>(null);
  const bottomRef = useRef<HTMLDivElement | null>(null);

  useEffect(() => {
    bottomRef.current?.scrollIntoView({ behavior: 'smooth' });
  }, [percakapan.pesan.length, isTyping]);

  const toggleRag = (msgId: string) => {
    setOpenRagIds((prev) => ({ ...prev, [msgId]: !prev[msgId] }));
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    const trimmed = inputText.trim();
    if (!trimmed || isTyping) return;
    onSendMessage(trimmed);
    setInputText('');
  };

  const handleQuickOrder = (produk: Produk, msgId: string) => {
    setOrderedFlashId(msgId);
    setTimeout(() => {
      setOrderedFlashId(null);
      onOrderProductFromChat(produk);
    }, 450);
  };

  return (
    <div className="flex-1 flex flex-col min-h-0">
      {/* Top Bar: Mascot Avatar, Bot Name, Green "Online" Dot, "Percakapan baru" Button */}
      <header className="px-4 pt-1.5 pb-2.5 bg-white/85 backdrop-blur-md border-b border-[#E5EEF9] flex items-center justify-between gap-2 shrink-0">
        <div className="flex items-center gap-2 min-w-0">
          <button
            type="button"
            onClick={onBack}
            aria-label="Kembali"
            className="w-8 h-8 rounded-full bg-[#F3F7FD] hover:bg-[#E6EFFB] flex items-center justify-center text-[#1F2A44] shrink-0"
          >
            <ArrowLeft className="w-4 h-4" />
          </button>

          <div className="relative w-10 h-10 rounded-full bg-[#EAF3FF] border border-white shadow-2xs flex items-center justify-center shrink-0">
            <SapaBotMascot size="sm" />
            <span className="absolute bottom-0 right-0 w-2.5 h-2.5 rounded-full bg-[#27AE60] ring-2 ring-white" />
          </div>

          <div className="min-w-0">
            <h1 className="text-[14.5px] font-bold text-[#1F2A44] truncate leading-tight">
              Sapa AI Asisten
            </h1>
            <div className="flex items-center gap-1.5 mt-0.5">
              <span className="w-1.5 h-1.5 rounded-full bg-[#27AE60]" />
              <span className="text-[11px] font-medium text-[#27AE60]">Online</span>
              <span className="text-[10.5px] text-[#6B7A99]">· RAG + LLM</span>
            </div>
          </div>
        </div>

        <button
          type="button"
          onClick={onNewConversation}
          className="px-2.5 py-1.5 rounded-[14px] bg-[#EAF3FF] hover:bg-[#DCEBFC] active:scale-95 text-[#2F80ED] text-[11px] font-bold inline-flex items-center gap-1 shrink-0 transition-all"
        >
          <MessageSquarePlus className="w-3.5 h-3.5" />
          Percakapan baru
        </button>
      </header>

      {/* Chat Messages Stream */}
      <div className="flex-1 overflow-y-auto no-scrollbar px-4 py-3.5 space-y-4">
        <div className="text-center">
          <span className="inline-block px-3 py-1 rounded-full bg-white/80 text-[10.5px] font-medium text-[#6B7A99] border border-[#E7EFFA]">
            {percakapan.tanggal} · Jawaban terverifikasi dari katalog & FAQ
          </span>
        </div>

        {percakapan.pesan.map((msg: PesanChat) => {
          const isUser = msg.pengirim === 'user';
          const linkedProduk = msg.produkId
            ? produkList.find((p) => p.id === msg.produkId)
            : undefined;
          const isRagOpen = !!openRagIds[msg.id];

          if (isUser) {
            return (
              <div key={msg.id} className="flex flex-col items-end">
                <div className="max-w-[80%] bg-[#2F80ED] text-white rounded-[22px] rounded-br-[6px] px-4 py-2.5 shadow-blue-glow">
                  <p className="text-[13.5px] leading-[1.5]">{msg.teks}</p>
                </div>
                <span className="mt-1 px-1 text-[10.5px] text-[#6B7A99]">{msg.waktu}</span>
              </div>
            );
          }

          return (
            <div key={msg.id} className="flex items-start gap-2">
              <div className="w-7 h-7 rounded-full bg-white shadow-xs border border-[#E7EFFA] flex items-center justify-center shrink-0 mt-0.5">
                <SapaBotMascot size="xs" />
              </div>

              <div className="flex-1 min-w-0 max-w-[86%]">
                {/* White Bot Chat Bubble */}
                <div className="bg-white rounded-[22px] rounded-tl-[6px] p-3.5 shadow-soft border border-[#ECF2FB]">
                  <p className="text-[13.5px] text-[#1F2A44] leading-[1.55]">{msg.teks}</p>

                  {/* Inline Product Card inside Bot Answer */}
                  {linkedProduk && (
                    <div className="mt-3 p-2.5 rounded-[18px] bg-[#F6FAFF] border border-[#DCEBFC]">
                      <div className="flex items-center gap-2.5">
                        <img
                          src={linkedProduk.gambar}
                          alt={linkedProduk.nama}
                          className="w-14 h-14 rounded-[13px] object-cover bg-white shrink-0"
                        />
                        <div className="min-w-0 flex-1">
                          <span className="text-[10px] font-semibold text-[#27AE60]">
                            Stok: {linkedProduk.stok} unit
                          </span>
                          <h4 className="text-[12.5px] font-bold text-[#1F2A44] truncate">
                            {linkedProduk.nama}
                          </h4>
                          <p className="text-[13.5px] font-extrabold text-[#2F80ED]">
                            {formatRupiah(linkedProduk.harga)}
                          </p>
                        </div>
                      </div>

                      <div className="mt-2.5 grid grid-cols-2 gap-2">
                        <button
                          type="button"
                          onClick={() => onViewProduct(linkedProduk)}
                          className="py-1.5 px-2.5 rounded-[12px] bg-white hover:bg-[#EEF5FD] text-[#1F2A44] border border-[#D7E6FA] text-[12px] font-semibold inline-flex items-center justify-center gap-1 transition-colors"
                        >
                          <Eye className="w-3.5 h-3.5 text-[#2F80ED]" />
                          Lihat
                        </button>
                        <button
                          type="button"
                          onClick={() => handleQuickOrder(linkedProduk, msg.id)}
                          className={`py-1.5 px-2.5 rounded-[12px] text-white text-[12px] font-bold inline-flex items-center justify-center gap-1 transition-all ${
                            orderedFlashId === msg.id
                              ? 'bg-[#27AE60]'
                              : 'bg-[#2F80ED] hover:bg-[#1E64C8]'
                          }`}
                        >
                          {orderedFlashId === msg.id ? (
                            <>
                              <Check className="w-3.5 h-3.5" />
                              Dipesan
                            </>
                          ) : (
                            <>
                              <ShoppingBag className="w-3.5 h-3.5" />
                              Pesan
                            </>
                          )}
                        </button>
                      </div>
                    </div>
                  )}
                </div>

                {/* Collapsible "Sumber jawaban" RAG Chip */}
                {msg.sumberRag && (
                  <div className="mt-1.5">
                    <button
                      type="button"
                      onClick={() => toggleRag(msg.id)}
                      className="inline-flex items-center gap-1.5 px-2.5 py-1 rounded-full bg-white hover:bg-[#F2F7FF] border border-[#DCE8F8] text-[11px] font-semibold text-[#2F80ED] shadow-2xs transition-colors"
                    >
                      <BookOpen className="w-3 h-3" />
                      <span>Sumber jawaban</span>
                      <span className="px-1.5 py-0.2 rounded-full bg-[#E7F7EE] text-[#27AE60] text-[10px] font-bold">
                        {msg.sumberRag.skorKemiripan.toFixed(2)}
                      </span>
                      {isRagOpen ? (
                        <ChevronUp className="w-3 h-3 text-[#6B7A99]" />
                      ) : (
                        <ChevronDown className="w-3 h-3 text-[#6B7A99]" />
                      )}
                    </button>

                    {isRagOpen && (
                      <div className="mt-1.5 p-3 rounded-[16px] bg-white/95 border border-[#DCE8F8] shadow-xs text-[11.5px]">
                        <div className="flex items-center justify-between gap-2">
                          <span className="px-2 py-0.5 rounded-md bg-[#EAF3FF] text-[#2F80ED] text-[10px] font-bold">
                            {msg.sumberRag.tipeSumber}
                          </span>
                          <span className="text-[10.5px] font-semibold text-[#27AE60]">
                            Kemiripan RAG: {(msg.sumberRag.skorKemiripan * 100).toFixed(0)}% (
                            {msg.sumberRag.skorKemiripan.toFixed(2)})
                          </span>
                        </div>
                        <p className="mt-1.5 font-semibold text-[#1F2A44]">
                          {msg.sumberRag.judulSumber}
                        </p>
                        <p className="mt-1 text-[#6B7A99] leading-relaxed italic">
                          &ldquo;{msg.sumberRag.kutipan}&rdquo;
                        </p>
                      </div>
                    )}
                  </div>
                )}

                {/* Timestamp & Thumbs Up/Down Feedback Row */}
                <div className="mt-1.5 px-1 flex items-center justify-between">
                  <span className="text-[10.5px] text-[#6B7A99]">{msg.waktu}</span>
                  <div className="flex items-center gap-1">
                    <span className="text-[10px] text-[#6B7A99] mr-0.5">Membantu?</span>
                    <button
                      type="button"
                      onClick={() => onFeedback(msg.id, 'up')}
                      aria-label="Jawaban membantu"
                      className={`w-6 h-6 rounded-full flex items-center justify-center transition-colors ${
                        msg.feedback === 'up'
                          ? 'bg-[#E7F7EE] text-[#27AE60]'
                          : 'bg-white/80 text-[#6B7A99] hover:text-[#1F2A44] border border-[#E8EFFA]'
                      }`}
                    >
                      <ThumbsUp className="w-3 h-3" />
                    </button>
                    <button
                      type="button"
                      onClick={() => onFeedback(msg.id, 'down')}
                      aria-label="Jawaban kurang tepat"
                      className={`w-6 h-6 rounded-full flex items-center justify-center transition-colors ${
                        msg.feedback === 'down'
                          ? 'bg-[#FEECEC] text-[#E53935]'
                          : 'bg-white/80 text-[#6B7A99] hover:text-[#1F2A44] border border-[#E8EFFA]'
                      }`}
                    >
                      <ThumbsDown className="w-3 h-3" />
                    </button>
                  </div>
                </div>
              </div>
            </div>
          );
        })}

        {/* Typing Indicator State */}
        {isTyping && (
          <div className="flex items-start gap-2">
            <div className="w-7 h-7 rounded-full bg-white shadow-xs border border-[#E7EFFA] flex items-center justify-center shrink-0">
              <SapaBotMascot size="xs" />
            </div>
            <div className="bg-white rounded-[20px] rounded-tl-[6px] px-4 py-3 shadow-soft border border-[#ECF2FB] inline-flex items-center gap-2.5">
              <div className="flex items-center gap-1">
                <span className="w-2 h-2 rounded-full bg-[#2F80ED] typing-dot-1" />
                <span className="w-2 h-2 rounded-full bg-[#2F80ED] typing-dot-2" />
                <span className="w-2 h-2 rounded-full bg-[#2F80ED] typing-dot-3" />
              </div>
              <span className="text-[11.5px] text-[#6B7A99] font-medium">
                Mencari konteks RAG...
              </span>
            </div>
          </div>
        )}

        <div ref={bottomRef} />
      </div>

      {/* Quick Reply Chips + Bottom Input Bar */}
      <div className="bg-white/95 backdrop-blur-md border-t border-[#E6EFFB] pt-2.5 pb-4 px-3.5 shrink-0">
        <div className="flex items-center gap-1.5 overflow-x-auto no-scrollbar pb-2">
          {QUICK_REPLIES.map((chip) => (
            <button
              key={chip}
              type="button"
              disabled={isTyping}
              onClick={() => onSendMessage(chip)}
              className="px-3 py-1.5 rounded-full bg-[#F2F7FF] hover:bg-[#E1EEFF] active:scale-95 text-[#2F80ED] border border-[#D4E6FC] text-[11.5px] font-semibold whitespace-nowrap transition-all disabled:opacity-50"
            >
              {chip}
            </button>
          ))}
        </div>

        <form onSubmit={handleSubmit} className="flex items-center gap-2">
          <input
            type="text"
            value={inputText}
            onChange={(e) => setInputText(e.target.value)}
            placeholder="Tulis pertanyaan produk atau pesanan..."
            className="flex-1 h-11 px-4 rounded-full bg-[#F3F7FD] border border-[#E1ECFA] text-[13.5px] text-[#1F2A44] placeholder:text-[#6B7A99] focus:outline-none focus:border-[#2F80ED] focus:bg-white transition-colors"
          />
          <button
            type="submit"
            disabled={!inputText.trim() || isTyping}
            aria-label="Kirim pesan"
            className="w-11 h-11 rounded-full bg-[#2F80ED] hover:bg-[#1E64C8] disabled:bg-[#B7D2F7] text-white flex items-center justify-center shadow-blue-glow active:scale-95 transition-all shrink-0"
          >
            <Send className="w-4 h-4 translate-x-[0.5px]" />
          </button>
        </form>
      </div>
    </div>
  );
};

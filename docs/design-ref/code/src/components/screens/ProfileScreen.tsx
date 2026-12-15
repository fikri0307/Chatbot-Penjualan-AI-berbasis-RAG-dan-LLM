import React, { useState } from 'react';
import {
  Bell,
  BookOpenCheck,
  Check,
  ChevronRight,
  CreditCard,
  MapPin,
  Sparkles,
  Sliders,
} from 'lucide-react';
import { BrandLogo, SapaBotMascot } from '../Mascot';

interface ProfileScreenProps {
  appName: string;
  userName: string;
  totalOrders: number;
  totalChats: number;
  onUpdateProfile: (nextAppName: string, nextUserName: string) => void;
  onOpenChat: () => void;
}

export const ProfileScreen: React.FC<ProfileScreenProps> = ({
  appName,
  userName,
  totalOrders,
  totalChats,
  onUpdateProfile,
  onOpenChat,
}) => {
  const [draftApp, setDraftApp] = useState(appName);
  const [draftUser, setDraftUser] = useState(userName);
  const [savedToast, setSavedToast] = useState(false);
  const [aiMemoryEnabled, setAiMemoryEnabled] = useState(true);

  const handleSave = (e: React.FormEvent) => {
    e.preventDefault();
    onUpdateProfile(draftApp.trim() || 'SapaMart', draftUser.trim() || 'Nadia');
    setSavedToast(true);
    setTimeout(() => setSavedToast(false), 1500);
  };

  return (
    <div className="flex-1 overflow-y-auto no-scrollbar pb-28 px-5">
      <header className="pt-2 pb-3 flex items-center justify-between">
        <div>
          <h1 className="text-[20px] font-bold text-[#1F2A44]">Profil Saya</h1>
          <p className="text-[12px] text-[#6B7A99]">Akun & preferensi asisten AI</p>
        </div>
        <BrandLogo size={36} />
      </header>

      {/* User Card */}
      <section className="bg-white rounded-[26px] p-4 shadow-soft border border-[#EEF3FA] flex items-center gap-3.5">
        <div className="w-14 h-14 rounded-full bg-gradient-to-br from-[#2F80ED] to-[#63A8FF] text-white font-extrabold text-[19px] flex items-center justify-center shrink-0 shadow-blue-glow">
          {userName.slice(0, 1).toUpperCase()}
        </div>
        <div className="min-w-0 flex-1">
          <div className="flex items-center gap-2">
            <h2 className="text-[16px] font-bold text-[#1F2A44] truncate">{userName} Putri</h2>
            <span className="px-2 py-0.5 rounded-full bg-[#FFF4E0] text-[#B86E00] text-[10px] font-bold">
              Member Gold
            </span>
          </div>
          <p className="text-[12px] text-[#6B7A99] truncate">nadia.putri@email.id · Jakarta</p>
        </div>
      </section>

      {/* Stats Grid */}
      <section className="mt-3.5 grid grid-cols-3 gap-2.5">
        <div className="bg-white rounded-[20px] p-3 text-center shadow-soft border border-[#EEF3FA]">
          <p className="text-[17px] font-extrabold text-[#2F80ED]">{totalOrders}</p>
          <p className="text-[11px] text-[#6B7A99] font-medium">Pesanan</p>
        </div>
        <div className="bg-white rounded-[20px] p-3 text-center shadow-soft border border-[#EEF3FA]">
          <p className="text-[17px] font-extrabold text-[#27AE60]">{totalChats}</p>
          <p className="text-[11px] text-[#6B7A99] font-medium">Sesi Chat AI</p>
        </div>
        <div className="bg-white rounded-[20px] p-3 text-center shadow-soft border border-[#EEF3FA]">
          <p className="text-[17px] font-extrabold text-[#FFB84D]">95%</p>
          <p className="text-[11px] text-[#6B7A99] font-medium">Akurasi RAG</p>
        </div>
      </section>

      {/* AI Shopping Assistant Preference Card */}
      <section className="mt-3.5 bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA]">
        <div className="flex items-center justify-between">
          <div className="flex items-center gap-2.5">
            <div className="w-10 h-10 rounded-[14px] bg-[#EAF3FF] flex items-center justify-center">
              <SapaBotMascot size="xs" />
            </div>
            <div>
              <h3 className="text-[13.5px] font-bold text-[#1F2A44]">
                Personalisasi Rekomendasi AI
              </h3>
              <p className="text-[11.5px] text-[#6B7A99]">
                Sesuaikan jawaban berdasarkan riwayat belanja
              </p>
            </div>
          </div>
          <button
            type="button"
            role="switch"
            aria-checked={aiMemoryEnabled}
            onClick={() => setAiMemoryEnabled((v) => !v)}
            className={`w-11 h-6 rounded-full p-0.5 transition-colors ${
              aiMemoryEnabled ? 'bg-[#27AE60]' : 'bg-[#CBD6E8]'
            }`}
          >
            <div
              className={`w-5 h-5 rounded-full bg-white shadow-xs transition-transform ${
                aiMemoryEnabled ? 'translate-x-5' : 'translate-x-0'
              }`}
            />
          </button>
        </div>

        <button
          type="button"
          onClick={onOpenChat}
          className="mt-3 w-full py-2 rounded-[14px] bg-[#F3F8FF] text-[#2F80ED] text-[12px] font-bold inline-flex items-center justify-center gap-1.5"
        >
          <Sparkles className="w-3.5 h-3.5" />
          Tes Konsultasi Asisten AI
        </button>
      </section>

      {/* Editable App Branding & Greeting Name */}
      <form
        onSubmit={handleSave}
        className="mt-3.5 bg-white rounded-[24px] p-4 shadow-soft border border-[#EEF3FA] space-y-3"
      >
        <div className="flex items-center gap-2">
          <Sliders className="w-4 h-4 text-[#2F80ED]" />
          <h3 className="text-[13.5px] font-bold text-[#1F2A44]">
            Kustomisasi Nama Aplikasi & Sapaan
          </h3>
        </div>
        <div className="grid grid-cols-2 gap-2.5">
          <div>
            <label className="block text-[11px] font-semibold text-[#6B7A99] mb-1">
              Nama Aplikasi
            </label>
            <input
              type="text"
              value={draftApp}
              onChange={(e) => setDraftApp(e.target.value)}
              className="w-full h-9 px-3 rounded-[12px] bg-[#F5F8FD] border border-[#E1ECFA] text-[12.5px] font-semibold text-[#1F2A44] focus:outline-none focus:border-[#2F80ED]"
            />
          </div>
          <div>
            <label className="block text-[11px] font-semibold text-[#6B7A99] mb-1">
              Nama Panggilan
            </label>
            <input
              type="text"
              value={draftUser}
              onChange={(e) => setDraftUser(e.target.value)}
              className="w-full h-9 px-3 rounded-[12px] bg-[#F5F8FD] border border-[#E1ECFA] text-[12.5px] font-semibold text-[#1F2A44] focus:outline-none focus:border-[#2F80ED]"
            />
          </div>
        </div>
        <button
          type="submit"
          className={`w-full py-2 rounded-[14px] text-[12.5px] font-bold text-white inline-flex items-center justify-center gap-1.5 transition-colors ${
            savedToast ? 'bg-[#27AE60]' : 'bg-[#2F80ED] hover:bg-[#1E64C8]'
          }`}
        >
          {savedToast ? (
            <>
              <Check className="w-3.5 h-3.5" />
              Tersimpan!
            </>
          ) : (
            'Simpan Pengaturan'
          )}
        </button>
      </form>

      {/* Account Menu */}
      <section className="mt-3.5 bg-white rounded-[24px] p-2 shadow-soft border border-[#EEF3FA] divide-y divide-[#F1F5FB]">
        {[
          { icon: MapPin, label: 'Alamat Pengiriman Tersimpan', sub: 'Kemang Raya No. 42, Jaksel' },
          { icon: CreditCard, label: 'Metode Pembayaran', sub: 'QRIS & BCA Virtual Account' },
          { icon: BookOpenCheck, label: 'Basis Pengetahuan RAG Toko', sub: '6 Produk · 14 Dokumen FAQ' },
          { icon: Bell, label: 'Notifikasi Promo & Pesanan', sub: 'Aktif' },
        ].map((row) => (
          <div
            key={row.label}
            className="px-3 py-2.5 flex items-center justify-between gap-3"
          >
            <div className="flex items-center gap-3 min-w-0">
              <div className="w-8 h-8 rounded-[11px] bg-[#F3F8FF] text-[#2F80ED] flex items-center justify-center shrink-0">
                <row.icon className="w-4 h-4" />
              </div>
              <div className="min-w-0">
                <p className="text-[12.5px] font-semibold text-[#1F2A44] truncate">{row.label}</p>
                <p className="text-[11px] text-[#6B7A99] truncate">{row.sub}</p>
              </div>
            </div>
            <ChevronRight className="w-4 h-4 text-[#6B7A99] shrink-0" />
          </div>
        ))}
      </section>
    </div>
  );
};

import React from 'react';
import { PastelTone } from '../types/app';

interface MascotProps {
  size?: 'xs' | 'sm' | 'md' | 'lg' | 'hero';
  className?: string;
  animated?: boolean;
}

/**
 * Original friendly vector mascot "SapaBot":
 * A rounded shopping-bag robot character with warm amber bag handle & antenna,
 * sky-blue 3D body shell, dark navy visor with cheerful cyan eyes & smile.
 */
export const SapaBotMascot: React.FC<MascotProps> = ({
  size = 'md',
  className = '',
  animated = false,
}) => {
  const pxMap = {
    xs: 28,
    sm: 36,
    md: 44,
    lg: 68,
    hero: 108,
  };
  const dim = pxMap[size];

  return (
    <svg
      width={dim}
      height={dim}
      viewBox="0 0 120 120"
      fill="none"
      xmlns="http://www.w3.org/2000/svg"
      className={`${animated ? 'animate-float' : ''} ${className}`}
      aria-label="Maskot Asisten AI SapaBot"
    >
      <defs>
        <linearGradient id="botBodyGrad" x1="26" y1="28" x2="94" y2="104" gradientUnits="userSpaceOnUse">
          <stop offset="0%" stopColor="#FFFFFF" />
          <stop offset="58%" stopColor="#EAF3FF" />
          <stop offset="100%" stopColor="#C9DFFA" />
        </linearGradient>
        <linearGradient id="botAccentBlue" x1="30" y1="30" x2="90" y2="95" gradientUnits="userSpaceOnUse">
          <stop offset="0%" stopColor="#56A0FF" />
          <stop offset="100%" stopColor="#2F80ED" />
        </linearGradient>
        <linearGradient id="botAmberHandle" x1="40" y1="10" x2="80" y2="36" gradientUnits="userSpaceOnUse">
          <stop offset="0%" stopColor="#FFD27D" />
          <stop offset="100%" stopColor="#FFB84D" />
        </linearGradient>
        <linearGradient id="botVisorGrad" x1="34" y1="44" x2="86" y2="78" gradientUnits="userSpaceOnUse">
          <stop offset="0%" stopColor="#273659" />
          <stop offset="100%" stopColor="#162038" />
        </linearGradient>
        <filter id="botDropShadow" x="12" y="16" width="96" height="98" filterUnits="userSpaceOnUse">
          <feDropShadow dx="0" dy="6" stdDeviation="5" floodColor="#1F2A44" floodOpacity="0.16" />
        </filter>
      </defs>

      {/* Subtle ground shadow */}
      <ellipse cx="60" cy="109" rx="28" ry="5" fill="#1F2A44" fillOpacity="0.12" />

      {/* Shopping-bag curved handle + smart antenna */}
      <path
        d="M43 34V25C43 16.7157 49.7157 10 58 10H62C70.2843 10 77 16.7157 77 25V34"
        stroke="url(#botAmberHandle)"
        strokeWidth="7"
        strokeLinecap="round"
      />
      {/* Antenna glowing tip */}
      <circle cx="84" cy="20" r="6" fill="#FFB84D" />
      <circle cx="82" cy="18" r="2" fill="#FFF7E6" />

      {/* Side ear pods */}
      <rect x="16" y="52" width="10" height="22" rx="5" fill="url(#botAccentBlue)" />
      <rect x="94" y="52" width="10" height="22" rx="5" fill="url(#botAccentBlue)" />

      {/* Main rounded robot shopping-bag body */}
      <g filter="url(#botDropShadow)">
        <rect x="23" y="30" width="74" height="68" rx="26" fill="url(#botBodyGrad)" />
        <rect
          x="23.75"
          y="30.75"
          width="72.5"
          height="66.5"
          rx="25.25"
          stroke="#FFFFFF"
          strokeOpacity="0.9"
          strokeWidth="1.5"
        />
      </g>

      {/* Bag handle rivets */}
      <circle cx="43" cy="36" r="3.5" fill="#2F80ED" />
      <circle cx="77" cy="36" r="3.5" fill="#2F80ED" />

      {/* Friendly LED Visor */}
      <rect x="32" y="43" width="56" height="33" rx="15" fill="url(#botVisorGrad)" />
      {/* Visor glossy reflection */}
      <path
        d="M39 47H62C64 47 64 50 61 50H39C37 50 37 47 39 47Z"
        fill="#FFFFFF"
        fillOpacity="0.14"
      />

      {/* Happy Glowing Eyes */}
      <path
        d="M43 58C44.5 54.5 49.5 54.5 51 58"
        stroke="#63E6FF"
        strokeWidth="3.8"
        strokeLinecap="round"
      />
      <path
        d="M69 58C70.5 54.5 75.5 54.5 77 58"
        stroke="#63E6FF"
        strokeWidth="3.8"
        strokeLinecap="round"
      />

      {/* Rosy pastel cheeks */}
      <ellipse cx="41" cy="64" rx="3.5" ry="2" fill="#FF9EB5" fillOpacity="0.65" />
      <ellipse cx="79" cy="64" rx="3.5" ry="2" fill="#FF9EB5" fillOpacity="0.65" />

      {/* Warm friendly smile */}
      <path
        d="M54 64.5C56.2 67.5 63.8 67.5 66 64.5"
        stroke="#63E6FF"
        strokeWidth="3.2"
        strokeLinecap="round"
      />

      {/* Shopping bag front pocket / badge */}
      <rect x="44" y="81" width="32" height="11" rx="5.5" fill="#DCEBFC" />
      <circle cx="52" cy="86.5" r="3" fill="#FFB84D" />
      <rect x="58" y="85" width="12" height="3" rx="1.5" fill="#2F80ED" />

      {/* Waving little hand on right */}
      <path
        d="M97 74C104 71 108 64 106 59"
        stroke="#2F80ED"
        strokeWidth="5"
        strokeLinecap="round"
      />
      <circle cx="106" cy="58" r="4.5" fill="#FFB84D" />
    </svg>
  );
};

/**
 * Original circular app logo mark for header & branding
 */
export const BrandLogo: React.FC<{ size?: number }> = ({ size = 40 }) => (
  <svg
    width={size}
    height={size}
    viewBox="0 0 48 48"
    fill="none"
    xmlns="http://www.w3.org/2000/svg"
    aria-label="Logo Aplikasi"
  >
    <defs>
      <linearGradient id="logoCircleGrad" x1="4" y1="4" x2="44" y2="44" gradientUnits="userSpaceOnUse">
        <stop offset="0%" stopColor="#4B96F8" />
        <stop offset="100%" stopColor="#2F80ED" />
      </linearGradient>
    </defs>
    <circle cx="24" cy="24" r="22" fill="url(#logoCircleGrad)" />
    <circle cx="24" cy="24" r="21" stroke="#FFFFFF" strokeOpacity="0.35" strokeWidth="1.5" />
    {/* Stylized smiling AI shopping bag */}
    <path
      d="M18.5 18V15.5C18.5 12.4624 20.9624 10 24 10C27.0376 10 29.5 12.4624 29.5 15.5V18"
      stroke="#FFB84D"
      strokeWidth="3"
      strokeLinecap="round"
    />
    <rect x="13" y="17" width="22" height="19" rx="7" fill="#FFFFFF" />
    <circle cx="20" cy="25" r="1.8" fill="#1F2A44" />
    <circle cx="28" cy="25" r="1.8" fill="#1F2A44" />
    <path
      d="M21 29C22.4 30.6 25.6 30.6 27 29"
      stroke="#2F80ED"
      strokeWidth="2.2"
      strokeLinecap="round"
    />
    {/* AI Sparkle star */}
    <path
      d="M35.5 11L36.5 13.5L39 14.5L36.5 15.5L35.5 18L34.5 15.5L32 14.5L34.5 13.5L35.5 11Z"
      fill="#FFB84D"
    />
  </svg>
);

/**
 * Soft 3D / gradient illustrations inside pastel rounded-square tiles
 * (mint, peach, lavender, light yellow, sky)
 */
export const CategoryTileIcon: React.FC<{
  pastel: PastelTone;
  iconKey: 'all' | 'audio' | 'skincare' | 'home' | 'desk';
  active?: boolean;
  size?: 'sm' | 'md';
}> = ({ pastel, iconKey, active = false, size = 'md' }) => {
  const pastelBg: Record<PastelTone, string> = {
    sky: 'from-[#DCEBFE] to-[#C2DCFA]',
    mint: 'from-[#D6F7E6] to-[#B6EED1]',
    peach: 'from-[#FFE6D1] to-[#FFD2B0]',
    lavender: 'from-[#EAE2FF] to-[#D6C7FF]',
    yellow: 'from-[#FFF2C6] to-[#FFE394]',
  };

  const boxClass = size === 'sm' ? 'w-7 h-7 rounded-[10px]' : 'w-12 h-12 rounded-[16px]';
  const svgSize = size === 'sm' ? 18 : 28;

  return (
    <div
      className={`${boxClass} bg-gradient-to-br ${pastelBg[pastel]} flex items-center justify-center shrink-0 transition-transform ${
        active ? 'ring-2 ring-[#2F80ED]/40 scale-105' : ''
      }`}
      style={{
        boxShadow: 'inset 0 1.5px 2px rgba(255,255,255,0.85), 0 4px 10px rgba(31,42,68,0.06)',
      }}
    >
      {iconKey === 'all' && (
        <svg width={svgSize} height={svgSize} viewBox="0 0 28 28" fill="none">
          <rect x="4" y="4" width="9" height="9" rx="3.5" fill="#2F80ED" />
          <rect x="15" y="4" width="9" height="9" rx="3.5" fill="#63A4FF" />
          <rect x="4" y="15" width="9" height="9" rx="3.5" fill="#FFB84D" />
          <rect x="15" y="15" width="9" height="9" rx="3.5" fill="#2F80ED" fillOpacity="0.7" />
        </svg>
      )}
      {iconKey === 'audio' && (
        <svg width={svgSize} height={svgSize} viewBox="0 0 28 28" fill="none">
          <defs>
            <linearGradient id="mint3d" x1="6" y1="5" x2="22" y2="23" gradientUnits="userSpaceOnUse">
              <stop offset="0%" stopColor="#34D399" />
              <stop offset="100%" stopColor="#059669" />
            </linearGradient>
          </defs>
          <path
            d="M7 15V13C7 9.13401 10.134 6 14 6C17.866 6 21 9.13401 21 13V15"
            stroke="url(#mint3d)"
            strokeWidth="3"
            strokeLinecap="round"
          />
          <rect x="5" y="13.5" width="4.8" height="8" rx="2.4" fill="url(#mint3d)" />
          <rect x="18.2" y="13.5" width="4.8" height="8" rx="2.4" fill="url(#mint3d)" />
          <circle cx="7.2" cy="16" r="1" fill="#FFFFFF" fillOpacity="0.65" />
        </svg>
      )}
      {iconKey === 'skincare' && (
        <svg width={svgSize} height={svgSize} viewBox="0 0 28 28" fill="none">
          <defs>
            <linearGradient id="peach3d" x1="8" y1="5" x2="20" y2="24" gradientUnits="userSpaceOnUse">
              <stop offset="0%" stopColor="#FB923C" />
              <stop offset="100%" stopColor="#EA580C" />
            </linearGradient>
          </defs>
          <rect x="11.5" y="4.5" width="5" height="3.5" rx="1.2" fill="#FDBA74" />
          <rect x="10.5" y="7.5" width="7" height="2.5" rx="1" fill="#FFF7ED" />
          <rect x="8.5" y="10" width="11" height="13.5" rx="4.5" fill="url(#peach3d)" />
          <rect x="10.5" y="13.5" width="7" height="6" rx="2" fill="#FFF7ED" fillOpacity="0.88" />
        </svg>
      )}
      {iconKey === 'home' && (
        <svg width={svgSize} height={svgSize} viewBox="0 0 28 28" fill="none">
          <defs>
            <linearGradient id="lav3d" x1="7" y1="5" x2="21" y2="24" gradientUnits="userSpaceOnUse">
              <stop offset="0%" stopColor="#A78BFA" />
              <stop offset="100%" stopColor="#7C3AED" />
            </linearGradient>
          </defs>
          <rect x="8.5" y="8" width="11" height="15.5" rx="4" fill="url(#lav3d)" />
          <rect x="7.5" y="5.5" width="13" height="3.5" rx="1.75" fill="#C4B5FD" />
          <path d="M11.5 13.5H16.5" stroke="#FFFFFF" strokeOpacity="0.8" strokeWidth="2" strokeLinecap="round" />
        </svg>
      )}
      {iconKey === 'desk' && (
        <svg width={svgSize} height={svgSize} viewBox="0 0 28 28" fill="none">
          <defs>
            <linearGradient id="yel3d" x1="6" y1="6" x2="22" y2="22" gradientUnits="userSpaceOnUse">
              <stop offset="0%" stopColor="#FBBF24" />
              <stop offset="100%" stopColor="#D97706" />
            </linearGradient>
          </defs>
          <rect x="8" y="6.5" width="12" height="15" rx="4.5" fill="url(#yel3d)" />
          <rect x="10" y="9" width="8" height="8" rx="2.5" fill="#1F2A44" />
          <path d="M14 11V13.2L15.5 14.2" stroke="#FFD27D" strokeWidth="1.6" strokeLinecap="round" />
        </svg>
      )}
    </div>
  );
};

/**
 * Empty state illustration for Chat History
 */
export const EmptyChatIllustration: React.FC = () => (
  <svg width="132" height="116" viewBox="0 0 132 116" fill="none" xmlns="http://www.w3.org/2000/svg">
    <circle cx="66" cy="58" r="46" fill="#EAF3FF" />
    <rect
      x="24"
      y="30"
      width="64"
      height="44"
      rx="16"
      fill="#FFFFFF"
      stroke="#CBE0F8"
      strokeWidth="2"
    />
    <rect x="36" y="43" width="34" height="6" rx="3" fill="#BFD8F7" />
    <rect x="36" y="55" width="22" height="6" rx="3" fill="#DCEBFC" />
    <rect x="56" y="54" width="52" height="36" rx="14" fill="#2F80ED" />
    <circle cx="73" cy="72" r="3" fill="#FFFFFF" />
    <circle cx="82" cy="72" r="3" fill="#FFFFFF" />
    <circle cx="91" cy="72" r="3" fill="#FFB84D" />
    <circle cx="100" cy="28" r="6" fill="#FFB84D" />
    <circle cx="22" cy="76" r="4" fill="#8FB8E8" />
  </svg>
);

/**
 * Celebratory success illustration for Checkout completion
 */
export const OrderSuccessIllustration: React.FC = () => (
  <svg width="136" height="136" viewBox="0 0 136 136" fill="none" xmlns="http://www.w3.org/2000/svg">
    <circle cx="68" cy="68" r="56" fill="#E7F7EE" />
    <circle cx="68" cy="68" r="42" fill="#C7EED8" fillOpacity="0.65" />
    <circle cx="68" cy="68" r="31" fill="#27AE60" />
    <path
      d="M54 68.5L63.5 78L83 58.5"
      stroke="#FFFFFF"
      strokeWidth="6"
      strokeLinecap="round"
      strokeLinejoin="round"
    />
    {/* Decorative confetti sparkles */}
    <circle cx="24" cy="36" r="5" fill="#FFB84D" />
    <circle cx="112" cy="42" r="4" fill="#2F80ED" />
    <circle cx="106" cy="100" r="5.5" fill="#FFB84D" />
    <circle cx="28" cy="96" r="4" fill="#27AE60" />
    <path
      d="M98 20L100 25L105 27L100 29L98 34L96 29L91 27L96 25L98 20Z"
      fill="#FFB84D"
    />
  </svg>
);

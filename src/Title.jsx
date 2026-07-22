export default function Title({ onStart }) {
  return (
    <div className="flex flex-col justify-center items-center h-screen bg-gradient-to-br from-amber-500 via-orange-500 to-red-600 text-white font-sans relative overflow-hidden select-none">

      {/* 背景の光 */}
      <div className="absolute inset-0 bg-[radial-gradient(circle_at_center,rgba(255,255,255,0.2)_0%,transparent_60%)] pointer-events-none animate-pulse [animation-duration:4000ms]" />

      {/* タイトル */}
      <div className="text-center z-10 space-y-4">

        {/* サブタイトル */}
        <div className="animate-wiggle">
          <span className="inline-block bg-yellow-400 text-red-800 text-sm font-black px-4 py-1.5 rounded-full uppercase tracking-widest shadow-md -rotate-3 border-2 border-red-800">
            The Cooking Chaos Game
          </span>
        </div>

        {/* メインタイトル */}
        <div className="animate-bounce [animation-duration:2s] my-6">
          <h1 className="text-8xl md:text-9xl font-extrabold tracking-wider -rotate-3 text-yellow-300 drop-shadow-[0_12px_0_rgba(185,28,28,1)]">
            Order<span className="text-white">UP!</span>
          </h1>
        </div>

      </div>

      {/* スタートボタン */}
      <div className="mt-16 z-10">
        <button
          onClick={onStart}
          className="
            group
            relative
            inline-block
            px-12
            py-6
            bg-green-500
            hover:bg-green-400
            text-white
            font-black
            text-2xl
            md:text-3xl
            rounded-3xl
            border-4
            border-white
            shadow-[0_10px_0_#15803d]
            hover:shadow-[0_6px_0_#15803d]
            active:shadow-[0_0px_0_#15803d]
            active:translate-y-2.5
            transition-all
            duration-150
            hover:scale-110
            active:scale-95
            animate-pulse
            [animation-duration:1500ms]
            hover:animate-none
          "
        >
          <span className="flex items-center gap-3">
            <span className="group-hover:animate-bounce">
                🍔
            </span>

            <span className="group-hover:rotate-3 transition-transform">
                START COOKING
            </span>

            <span className="group-hover:animate-bounce [animation-delay:200ms]">
                🍳
            </span>
          </span>
        </button>
      </div>

      {/* クレジット */}
      <div className="absolute bottom-6 text-xs text-orange-200 font-bold tracking-widest animate-pulse [animation-duration:3000ms]">
        DEVELOPED BY FRONTEND DUO
      </div>

    </div>
  );
}
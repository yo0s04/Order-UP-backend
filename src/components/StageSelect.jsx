export default function StageSelect({
  levels,
  unlockedLevels,
  offline,
  onSelect,
}) {
  const colors = [
    "from-green-400 to-green-600",
    "from-yellow-400 to-orange-500",
    "from-pink-400 to-red-500",
    "from-blue-400 to-indigo-600",
    "from-purple-400 to-purple-700",
  ];

  return (
    <main
      className="
        min-h-screen
        w-screen
        bg-gradient-to-b
        from-sky-300
        to-green-200
        flex
        flex-col
        items-center
        justify-center
        p-10
      "
    >
      <h1 className="text-5xl font-extrabold text-white drop-shadow-lg mb-6">
        キッチンラッシュ
      </h1>

      {offline && (
        <div className="mb-6 rounded-lg bg-red-500 px-6 py-3 text-white font-bold shadow">
          オフラインモードで遊んでいます（スコアは保存されません）
        </div>
      )}

      <h2 className="text-2xl font-bold mb-14 text-gray-700">
        ステージを選んでください
      </h2>

      {levels.length > 0 && (
        <div className="relative w-full max-w-6xl mt-10">

          {/* 一本道 */}
          <div className="absolute top-14 left-16 right-16 h-4 rounded-full bg-yellow-700"></div>

          <div className="relative grid grid-cols-3 w-full">
            {levels.map((level, index) => {
              const unlocked = unlockedLevels.has(level.levelNumber);

              return (
                <button
                  key={level.levelNumber}
                  disabled={!unlocked}
                  onClick={() => onSelect(level.levelNumber)}
                  className="relative z-10 flex flex-col items-center group disabled:cursor-not-allowed"
                >
                  {/* ステージアイコン */}
                  <div
                    className={`
                      w-28 h-28 rounded-full
                      bg-gradient-to-br ${colors[index % colors.length]}
                      flex items-center justify-center
                      text-white text-3xl font-bold
                      shadow-xl
                      transition-all duration-300
                      ${
                        unlocked
                          ? "group-hover:scale-110 group-hover:-translate-y-2"
                          : "grayscale opacity-50"
                      }
                    `}
                  >
                    {unlocked ? level.levelNumber : "🔒"}
                  </div>

                  {/* DBから取得したステージ名 */}
                  <p className="mt-4 text-center text-xl font-bold text-gray-800">
                    {level.name}
                  </p>

                  {/* ロック表示 */}
                  {!unlocked && (
                    <p className="text-sm text-gray-500 mt-1">
                      LOCKED
                    </p>
                  )}
                </button>
              );
            })}
          </div>
        </div>
      )}

      <p className="mt-14 text-gray-700 text-lg">
        ステージを選択してください
      </p>
    </main>
  );
}
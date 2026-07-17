export default function StageSelect({ levels, unlockedLevels, offline, onSelect }) {
  return (
    <div className="stage-select">
      <h1>キッチンラッシュ</h1>
      {offline && <p className="offline-banner">オフラインモードで遊んでいます(スコアは保存されません)</p>}
      <p className="stage-select-desc">ステージを選んでください</p>
      <div className="stage-list">
        {levels.map((level) => {
          const unlocked = unlockedLevels.has(level.levelNumber)
          return (
            <button
              key={level.levelNumber}
              className={`stage-card ${unlocked ? '' : 'stage-locked'}`}
              disabled={!unlocked}
              onClick={() => onSelect(level.levelNumber)}
            >
              <div className="stage-number">ステージ {level.levelNumber}</div>
              <div className="stage-name">{level.name}</div>
              {!unlocked && <div className="stage-lock-icon">🔒</div>}
            </button>
          )
        })}
      </div>
    </div>
  )
}

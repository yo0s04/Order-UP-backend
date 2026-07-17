export default function ResultScreen({ result, offline, onRetry, onBackToStages, onNextLevel }) {
  const stars = result.stars

  return (
    <div className="result-screen">
      <h2>結果発表</h2>
      {offline && <p className="offline-banner">オフラインのため、この結果は保存されていません</p>}

      <div className="result-stars">
        {[1, 2, 3].map((n) => (
          <span key={n} className={n <= stars ? 'star star-filled' : 'star'}>
            ★
          </span>
        ))}
      </div>

      <div className="result-stats">
        <p>スコア: {result.score}</p>
        <p>提供できた料理: {result.servedCount}</p>
        <p>失敗(帰ってしまった客): {result.failedCount}</p>
        {result.isHighScore && <p className="new-record">🎉 新記録です!</p>}
      </div>

      {result.nextLevelUnlocked && (
        <p className="unlock-message">次のステージが解放されました!</p>
      )}

      <div className="result-buttons">
        <button onClick={onRetry}>もう一度プレイ</button>
        {result.nextLevelUnlocked && (
          <button onClick={() => onNextLevel(result.nextLevelNumber)}>次のステージへ</button>
        )}
        <button onClick={onBackToStages}>ステージ選択に戻る</button>
      </div>
    </div>
  )
}

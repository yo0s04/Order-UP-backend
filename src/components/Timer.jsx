export default function Timer({ secondsLeft }) {
  const isUrgent = secondsLeft <= 10
  return (
    <div className={`timer ${isUrgent ? 'timer-urgent' : ''}`}>
      残り時間: {secondsLeft}秒
    </div>
  )
}

import { useEffect, useRef, useState, useCallback } from 'react'
import { fetchAllLevels, fetchLevel, submitScore } from './api.js'
import {
  basketMatchesOrder,
  spawnCustomer,
  scoreForServing,
  SCORE_CUSTOMER_LEFT,
} from './gameLogic.js'
import Timer from './components/Timer.jsx'
import IngredientButton from './components/IngredientButton.jsx'
import Basket from './components/Basket.jsx'
import CustomerQueue from './components/CustomerQueue.jsx'
import StageSelect from './components/StageSelect.jsx'
import ResultScreen from './components/ResultScreen.jsx'

const TICK_MS = 200
const SPAWN_INTERVAL_MIN_MS = 3000
const SPAWN_INTERVAL_MAX_MS = 5000

function randomSpawnDelay() {
  return SPAWN_INTERVAL_MIN_MS + Math.random() * (SPAWN_INTERVAL_MAX_MS - SPAWN_INTERVAL_MIN_MS)
}

export default function Game() {
  // 'stage-select' | 'playing' | 'result'
  const [screen, setScreen] = useState('stage-select')
  const [levels, setLevels] = useState([])
  const [offline, setOffline] = useState(false)
  const [unlockedLevels, setUnlockedLevels] = useState(new Set([1]))

  const [currentLevel, setCurrentLevel] = useState(null)
  const [basket, setBasket] = useState([])
  const [customers, setCustomers] = useState([])
  const [score, setScore] = useState(0)
  const [servedCount, setServedCount] = useState(0)
  const [failedCount, setFailedCount] = useState(0)
  const [timeLeft, setTimeLeft] = useState(0)
  const [now, setNow] = useState(Date.now())
  const [result, setResult] = useState(null)

  const startTimeRef = useRef(null)
  const lastSpawnRef = useRef(null)
  const nextSpawnDelayRef = useRef(0)

  // 起動時にステージ一覧を取得(バックエンド不通ならオフラインデータへ)
  useEffect(() => {
    fetchAllLevels().then(({ levels, offline }) => {
      setLevels(levels)
      setOffline(offline)
    })
  }, [])

  const startGame = useCallback(async (levelNumber) => {
    const { level } = await fetchLevel(levelNumber)
    if (!level) return

    setCurrentLevel(level)
    setBasket([])
    setCustomers([])
    setScore(0)
    setServedCount(0)
    setFailedCount(0)
    setResult(null)
    setTimeLeft(level.timeLimitSeconds)

    const t = Date.now()
    startTimeRef.current = t
    lastSpawnRef.current = t
    nextSpawnDelayRef.current = randomSpawnDelay()
    setNow(t)
    setScreen('playing')
  }, [])

  const endGame = useCallback(() => {
    setScreen('result')
    setCustomers([])
  }, [])

  // ゲームのメインループ(タイマー進行・客の来店/退店判定)
  useEffect(() => {
    if (screen !== 'playing' || !currentLevel) return

    const interval = setInterval(() => {
      const nowTime = Date.now()
      setNow(nowTime)

      const elapsed = (nowTime - startTimeRef.current) / 1000
      const remaining = Math.max(0, currentLevel.timeLimitSeconds - elapsed)
      setTimeLeft(Math.ceil(remaining))

      if (remaining <= 0) {
        endGame()
        return
      }

      // 10秒(ステージごとの customerPatienceSeconds)以内に提供されなかった客は帰ってしまう
      setCustomers((prev) => {
        const stillWaiting = []
        let leftCount = 0
        for (const c of prev) {
          const elapsedForCustomer = (nowTime - c.arrivedAt) / 1000
          if (elapsedForCustomer >= c.patienceSeconds) {
            leftCount += 1
          } else {
            stillWaiting.push(c)
          }
        }
        if (leftCount > 0) {
          setFailedCount((f) => f + leftCount)
          setScore((s) => s + leftCount * SCORE_CUSTOMER_LEFT)
        }
        return stillWaiting
      })

      // 新規客のスポーン(同時来店数の上限まで)
      if (nowTime - lastSpawnRef.current >= nextSpawnDelayRef.current) {
        setCustomers((prev) => {
          if (prev.length >= currentLevel.maxConcurrentCustomers) return prev
          const newCustomer = spawnCustomer(
            currentLevel.menu,
            currentLevel.customerPatienceSeconds,
            nowTime
          )
          return [...prev, newCustomer]
        })
        lastSpawnRef.current = nowTime
        nextSpawnDelayRef.current = randomSpawnDelay()
      }
    }, TICK_MS)

    return () => clearInterval(interval)
  }, [screen, currentLevel, endGame])

  // プレイ終了後、一度だけスコアをサーバーに送信する
  useEffect(() => {
    if (screen !== 'result' || !currentLevel) return
    let cancelled = false

    submitScore({
      levelNumber: currentLevel.levelNumber,
      score,
      servedCount,
      failedCount,
    }).then(({ result: res }) => {
      if (cancelled) return
      setResult(res)
      if (res.nextLevelUnlocked && res.nextLevelNumber) {
        setUnlockedLevels((prev) => new Set(prev).add(res.nextLevelNumber))
      }
    })

    return () => {
      cancelled = true
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [screen])

  const addIngredient = (name) => {
    setBasket((prev) => [...prev, name])
  }

  const discardIngredient = (index) => {
    setBasket((prev) => prev.filter((_, i) => i !== index))
  }

  const serveCustomer = (customer) => {
    if (!basketMatchesOrder(basket, customer.ingredients)) return

    setCustomers((prev) => {
      const points = scoreForServing(customer, prev)
      setScore((s) => s + points)
      return prev.filter((c) => c.id !== customer.id)
    })
    setServedCount((s) => s + 1)
    setBasket([])
  }

return (
  <>
    {screen === 'stage-select' && (
      <StageSelect
        levels={levels}
        unlockedLevels={unlockedLevels}
        offline={offline}
        onSelect={startGame}
      />
    )}

    {(screen === 'playing' || screen === 'result') && (
      <div className="app">

      {screen === 'playing' && currentLevel && (
        <div className="game-screen">
          <div className="game-header">
            <h2>{currentLevel.name}</h2>
            <Timer secondsLeft={timeLeft} />
            <div className="score-display">スコア: {score}</div>
          </div>

          <CustomerQueue customers={customers} now={now} onServe={serveCustomer} />

          <Basket items={basket} onDiscard={discardIngredient} />

          <div className="ingredient-panel">
            {currentLevel.ingredients.map((ing) => (
              <IngredientButton key={ing} name={ing} onClick={addIngredient} />
            ))}
          </div>
        </div>
      )}

      {screen === 'result' && result && (
        <ResultScreen
          result={result}
          offline={offline}
          onRetry={() => startGame(currentLevel.levelNumber)}
          onNextLevel={(n) => startGame(n)}
          onBackToStages={() => setScreen('stage-select')}
        />
      )}

      {screen === 'result' && !result && <p className="loading">結果を集計しています…</p>}
    </div>
    )}
    </>
  )
}

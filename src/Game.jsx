import { useEffect, useRef, useState, useCallback } from 'react'
import { fetchAllLevels, fetchLevel, submitScore } from './api.js'
import {
  basketMatchesOrder,
  spawnCustomer,
  scoreForServing,
  SCORE_CUSTOMER_LEFT,
} from './gameLogic.js'
import Timer from './components/Timer.jsx'
import CustomerQueue from './components/CustomerQueue.jsx'
import StageSelect from './components/StageSelect.jsx'
import ResultScreen from './components/ResultScreen.jsx'

// 画像インポート
import staff1Img from './assets/itiran.png'
import staff2Img from './assets/mac.png'
import staff3Img from './assets/saize.png'

const staffImages = [staff1Img, staff2Img, staff3Img]
const TICK_MS = 200
const SPAWN_INTERVAL_MIN_MS = 3000
const SPAWN_INTERVAL_MAX_MS = 5000

function randomSpawnDelay() {
  return SPAWN_INTERVAL_MIN_MS + Math.random() * (SPAWN_INTERVAL_MAX_MS - SPAWN_INTERVAL_MIN_MS)
}

export default function Game() {
  const [screen, setScreen] = useState('stage-select')
  const [levels, setLevels] = useState([])
  const [offline, setOffline] = useState(false)
  const [unlockedLevels, setUnlockedLevels] = useState(new Set([1]))

  const [currentLevel, setCurrentLevel] = useState(null)
  const [selectedIngredients, setSelectedIngredients] = useState([]) // かごの代わりに選択中の食材管理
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
    setSelectedIngredients([])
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
  }, [screen])

  // 食材ボタンのトグル（選択 / 選択解除）処理
  const toggleIngredient = (name) => {
    setSelectedIngredients((prev) => {
      if (prev.includes(name)) {
        return prev.filter((item) => item !== name) // 選択解除
      } else {
        return [...prev, name] // 選択追加
      }
    })
  }

  const serveCustomer = (customer) => {
    // 選択済みの食材と注文がマッチしているか判定
    if (!basketMatchesOrder(selectedIngredients, customer.ingredients)) return

    setCustomers((prev) => {
      const points = scoreForServing(customer, prev)
      setScore((s) => s + points)
      return prev.filter((c) => c.id !== customer.id)
    })
    setServedCount((s) => s + 1)
    setSelectedIngredients([]) // 提供後、選択状態をリセット
  }

  const currentStaffImage = currentLevel 
    ? staffImages[(currentLevel.levelNumber - 1) % staffImages.length] 
    : staffImages[0]

  // 食材を左右に半々で分配する処理
  const ingredients = currentLevel?.ingredients || []
  const halfIndex = Math.ceil(ingredients.length / 2)
  const leftIngredients = ingredients.slice(0, halfIndex)
  const rightIngredients = ingredients.slice(halfIndex)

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
        <div className="app max-w-4xl mx-auto min-h-screen flex flex-col justify-between">

        {screen === 'playing' && currentLevel && (
          <div className="game-screen flex flex-col min-h-screen justify-between">
            {/* ヘッダー情報 */}
            <div className="game-header flex justify-between items-center p-4 bg-amber-100/50 rounded-lg shadow-sm">
              <h2 className="text-xl font-bold text-amber-900">{currentLevel.name}</h2>
              <Timer secondsLeft={timeLeft} />
              <div className="score-display font-bold text-lg text-amber-900">スコア: {score}</div>
            </div>

            {/* 客と注文一覧エリア */}
            <div className="mt-auto">
              <CustomerQueue customers={customers} now={now} onServe={serveCustomer} />
            </div>

            {/* ★材料棚・従業員・食材エリア (茶色背景のカウンター) */}
            <div className="counter-shelf bg-amber-800 border-t-8 border-amber-900 p-6 shadow-2xl rounded-t-2xl">
              <div className="flex items-center justify-between gap-4 max-w-3xl mx-auto">
                
                {/* 左側の食材ボタン一覧 */}
                <div className="flex flex-wrap gap-3 justify-center flex-1">
                  {leftIngredients.map((ing) => {
                    const isSelected = selectedIngredients.includes(ing)
                    return (
                      <button
                        key={ing}
                        onClick={() => toggleIngredient(ing)}
                        className={`px-4 py-3 rounded-xl font-bold text-sm transition-all transform active:scale-95 shadow-md ${
                          isSelected
                            ? 'bg-amber-400 text-amber-950 border-4 border-amber-200 -translate-y-1'
                            : 'bg-amber-100 text-amber-900 hover:bg-amber-200 border-2 border-amber-300'
                        }`}
                      >
                        {ing} {isSelected && '✓'}
                      </button>
                    )
                  })}
                </div>

                {/* 中央：従業員画像 */}
                <div className="flex-shrink-0 flex items-center justify-center px-2">
                  <img 
                    src={currentStaffImage} 
                    alt="従業員" 
                    className="h-32 object-contain filter drop-shadow-md"
                  />
                </div>

                {/* 右側の食材ボタン一覧 */}
                <div className="flex flex-wrap gap-3 justify-center flex-1">
                  {rightIngredients.map((ing) => {
                    const isSelected = selectedIngredients.includes(ing)
                    return (
                      <button
                        key={ing}
                        onClick={() => toggleIngredient(ing)}
                        className={`px-4 py-3 rounded-xl font-bold text-sm transition-all transform active:scale-95 shadow-md ${
                          isSelected
                            ? 'bg-amber-400 text-amber-950 border-4 border-amber-200 -translate-y-1'
                            : 'bg-amber-100 text-amber-900 hover:bg-amber-200 border-2 border-amber-300'
                        }`}
                      >
                        {ing} {isSelected && '✓'}
                      </button>
                    )
                  })}
                </div>

              </div>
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

        {screen === 'result' && !result && <p className="loading py-20 text-center">結果を集計しています…</p>}
      </div>
      )}
    </>
  )
}
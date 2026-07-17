import { fallbackLevels, getFallbackLevel } from './data/fallbackLevels.js'

const API_BASE = 'http://localhost:8080/api'
const FETCH_TIMEOUT_MS = 2000

async function fetchWithTimeout(url, options = {}) {
  const controller = new AbortController()
  const timeoutId = setTimeout(() => controller.abort(), FETCH_TIMEOUT_MS)
  try {
    const res = await fetch(url, { ...options, signal: controller.signal })
    if (!res.ok) {
      throw new Error(`API error: ${res.status}`)
    }
    return await res.json()
  } finally {
    clearTimeout(timeoutId)
  }
}

/**
 * 全ステージ情報を取得する。バックエンドに接続できない場合は
 * オフラインデータ(fallbackLevels)にフォールバックする。
 */
export async function fetchAllLevels() {
  try {
    const data = await fetchWithTimeout(`${API_BASE}/levels`)
    return { levels: data, offline: false }
  } catch (err) {
    console.warn('バックエンドに接続できませんでした。オフラインデータを使用します。', err)
    return { levels: fallbackLevels, offline: true }
  }
}

/**
 * 指定ステージの情報を取得する。バックエンドに接続できない場合は
 * オフラインデータにフォールバックする。
 */
export async function fetchLevel(levelNumber) {
  try {
    const data = await fetchWithTimeout(`${API_BASE}/levels/${levelNumber}`)
    return { level: data, offline: false }
  } catch (err) {
    console.warn('バックエンドに接続できませんでした。オフラインデータを使用します。', err)
    return { level: getFallbackLevel(levelNumber), offline: true }
  }
}

/**
 * スコアを送信する。オフライン時はブラウザ内だけで完結する疑似結果を返す
 * (リロードすると消える)。
 */
export async function submitScore(payload) {
  try {
    const data = await fetchWithTimeout(`${API_BASE}/scores`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload),
    })
    return { result: data, offline: false }
  } catch (err) {
    console.warn('スコアの送信に失敗しました。ローカルで判定します。', err)
    const level = getFallbackLevel(payload.levelNumber)
    const stars = level
      ? level.starThresholds.filter((t) => payload.score >= t).length
      : 0
    const unlocked = level ? payload.score >= level.unlockScore : false
    const nextLevelExists = !!getFallbackLevel(payload.levelNumber + 1)
    return {
      result: {
        recordId: null,
        levelNumber: payload.levelNumber,
        score: payload.score,
        servedCount: payload.servedCount,
        failedCount: payload.failedCount,
        stars,
        nextLevelUnlocked: unlocked && nextLevelExists,
        nextLevelNumber: unlocked && nextLevelExists ? payload.levelNumber + 1 : null,
        isHighScore: false,
      },
      offline: true,
    }
  }
}

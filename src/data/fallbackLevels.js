// バックエンドに接続できない場合に使うオフライン用のステージデータ。
// overcooked-backend/src/main/java/com/kbit/overcooked/service/LevelService.java
// の内容と同期を保つこと。ここを変更したらバックエンド側も合わせて更新する。

export const fallbackLevels = [
  {
    levelNumber: 1,
    name: '朝食タイム',
    timeLimitSeconds: 60,
    maxConcurrentCustomers: 2,
    customerPatienceSeconds: 10,
    ingredients: ['パン', 'たまご', 'レタス', 'トマト', 'チーズ'],
    menu: [
      { menuId: 'l1_toast', name: 'シンプルトースト', ingredients: ['パン', 'チーズ'] },
      { menuId: 'l1_salad', name: 'モーニングサラダ', ingredients: ['レタス', 'トマト'] },
      { menuId: 'l1_sandwich', name: 'たまごサンド', ingredients: ['パン', 'たまご', 'レタス'] },
    ],
    starThresholds: [300, 600, 900],
    unlockScore: 400,
  },
  {
    levelNumber: 2,
    name: 'ランチラッシュ',
    timeLimitSeconds: 60,
    maxConcurrentCustomers: 3,
    customerPatienceSeconds: 8,
    ingredients: ['パン', 'たまご', 'レタス', 'トマト', 'チーズ', 'ベーコン', 'たまねぎ'],
    menu: [
      { menuId: 'l2_burger', name: '定番バーガー', ingredients: ['パン', 'チーズ', 'ベーコン'] },
      { menuId: 'l2_blt', name: 'BLTサンド', ingredients: ['パン', 'ベーコン', 'レタス', 'トマト'] },
      { menuId: 'l2_saladbowl', name: 'デラックスサラダ', ingredients: ['レタス', 'トマト', 'たまねぎ'] },
      { menuId: 'l2_eggmuffin', name: 'エッグマフィン', ingredients: ['パン', 'たまご', 'チーズ'] },
    ],
    starThresholds: [500, 900, 1300],
    unlockScore: 600,
  },
  {
    levelNumber: 3,
    name: 'ディナーの修羅場',
    timeLimitSeconds: 60,
    maxConcurrentCustomers: 4,
    customerPatienceSeconds: 7,
    ingredients: ['パン', 'たまご', 'レタス', 'トマト', 'チーズ', 'ベーコン', 'たまねぎ', 'パティ', 'ピクルス'],
    menu: [
      { menuId: 'l3_deluxeburger', name: 'デラックスバーガー', ingredients: ['パン', 'パティ', 'チーズ', 'ピクルス'] },
      { menuId: 'l3_clubsandwich', name: 'クラブサンド', ingredients: ['パン', 'ベーコン', 'たまご', 'レタス', 'トマト'] },
      { menuId: 'l3_onionrings', name: 'オニオンスペシャル', ingredients: ['たまねぎ', 'チーズ'] },
      { menuId: 'l3_fulldinner', name: 'シェフのディナープレート', ingredients: ['パティ', 'たまねぎ', 'トマト', 'チーズ'] },
    ],
    starThresholds: [700, 1200, 1800],
    unlockScore: Number.MAX_SAFE_INTEGER,
  },
]

export function getFallbackLevel(levelNumber) {
  return fallbackLevels.find((l) => l.levelNumber === levelNumber) ?? null
}

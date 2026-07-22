// バックエンドに接続できない場合に使うオフライン用のステージデータ。
// overcooked-backend/src/main/java/com/kbit/overcooked/config/DataLoader.java
// の内容と同期を保つこと。ここを変更したらバックエンド側も合わせて更新する。

export const fallbackLevels = [
  {
    levelNumber: 1,
    name: '一蘭',
    timeLimitSeconds: 60,
    maxConcurrentCustomers: 2,
    customerPatienceSeconds: 10,
    minSpawnIntervalMs: 3000,
    maxSpawnIntervalMs: 5000,
    ingredients: ['めん', 'スープ', 'たまご', '米'],
    menu: [
      { menuId: 'l1_tonkotsu', name: 'とんこつラーメン', ingredients: ['めん', 'スープ'] },
      { menuId: 'l1_tamago', name: 'たまご', ingredients: ['たまご'] },
      { menuId: 'l1_rice', name: '白米', ingredients: ['米'] },
    ],
    starThresholds: [300, 600, 900],
    unlockScore: 400,
  },
  {
    levelNumber: 2,
    name: 'マック',
    timeLimitSeconds: 60,
    maxConcurrentCustomers: 3,
    customerPatienceSeconds: 8,
    minSpawnIntervalMs: 2000,
    maxSpawnIntervalMs: 4000,
    ingredients: ['バンズ', 'パティ', 'チーズ', 'レタス', 'てりやき', '竜田', 'キャベツ', 'ポテト', 'ナゲット', 'コーラ', 'メロンソーダ'],
    menu: [
      { menuId: 'l2_cheeseburger', name: 'チーズバーガー', ingredients: ['バンズ', 'パティ', 'チーズ'] },
      { menuId: 'l2_teriyaki', name: 'てりやきバーガー', ingredients: ['レタス', 'てりやき', 'バンズ', 'パティ'] },
      { menuId: 'l2_chicken_tatsuta', name: 'チキン竜田バーガー', ingredients: ['バンズ', '竜田', 'キャベツ'] },
      { menuId: 'l2_potato', name: 'ポテト', ingredients: ['ポテト'] },
      { menuId: 'l2_cola', name: 'コーラ', ingredients: ['コーラ'] },
    ],
    starThresholds: [500, 900, 1300],
    unlockScore: 600,
  },
  {
    levelNumber: 3,
    name: 'サイゼリヤ',
    timeLimitSeconds: 60,
    maxConcurrentCustomers: 4,
    customerPatienceSeconds: 7,
    minSpawnIntervalMs: 1500,
    maxSpawnIntervalMs: 3000,
    ingredients: ['チーズ', '米', 'たまご', 'エビ', 'レタス', 'トマト', 'チキン', '小麦', 'チョコ'],
    menu: [
      { menuId: 'l3_doria', name: 'ドリア', ingredients: ['チーズ', '米'] },
      { menuId: 'l3_egg_doria', name: '卵ドリア', ingredients: ['チーズ', '米', 'たまご'] },
      { menuId: 'l3_shrimp_salad', name: '小エビのサラダ', ingredients: ['エビ', 'レタス', 'トマト'] },
      { menuId: 'l3_chicken_salad', name: 'チキンサラダ', ingredients: ['チキン', 'レタス', 'トマト'] },
      { menuId: 'l3_spicy_chicken', name: '辛味チキン', ingredients: ['チキン'] },
      { menuId: 'l3_margherita', name: 'マルゲリータ', ingredients: ['チーズ', 'トマト', '小麦'] },
      { menuId: 'l3_rice', name: 'ライス', ingredients: ['米'] },
      { menuId: 'l3_focaccia', name: 'フォッカチオ', ingredients: ['小麦'] },
      { menuId: 'l3_shrimp_doria', name: 'シュリンプドリア', ingredients: ['チーズ', '米', 'エビ'] },
      { menuId: 'l3_cake', name: 'ケーキ', ingredients: ['小麦', 'たまご', 'チョコ'] },
      { menuId: 'l3_tiramisu', name: 'ティラミス', ingredients: ['たまご', 'チーズ', 'チョコ'] },
    ],
    starThresholds: [700, 1200, 1800],
    unlockScore: Number.MAX_SAFE_INTEGER,
  },
]

export function getFallbackLevel(levelNumber) {
  return fallbackLevels.find((l) => l.levelNumber === levelNumber) ?? null
}
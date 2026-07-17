// ゲームの点数配分。ここを調整するとスコアバランスを変更できる。
export const SCORE_CORRECT_ORDER = 100 // 来店順どおりに提供できた場合
export const SCORE_WRONG_ORDER = 40    // 来店順を無視して提供した場合
export const SCORE_CUSTOMER_LEFT = -30 // 客が待ちきれず帰ってしまった場合

let customerIdCounter = 0

/**
 * かごの中身(材料の配列)と、客の注文(材料の配列)が
 * 完全一致するかどうかを判定する(順序は問わない)。
 */
export function basketMatchesOrder(basket, orderIngredients) {
  if (basket.length !== orderIngredients.length) return false
  const sortedBasket = [...basket].sort()
  const sortedOrder = [...orderIngredients].sort()
  return sortedBasket.every((item, i) => item === sortedOrder[i])
}

/**
 * メニューの中からランダムに1品選び、来店客オブジェクトを生成する。
 */
export function spawnCustomer(menu, patienceSeconds, now) {
  const dish = menu[Math.floor(Math.random() * menu.length)]
  customerIdCounter += 1
  return {
    id: `customer-${customerIdCounter}-${now}`,
    menuId: dish.menuId,
    dishName: dish.name,
    ingredients: dish.ingredients,
    arrivedAt: now,
    patienceSeconds,
  }
}

/**
 * 客の残り待ち時間(秒)を計算する。0以下になったら帰ってしまう。
 */
export function remainingPatience(customer, now) {
  const elapsedSeconds = (now - customer.arrivedAt) / 1000
  return Math.max(0, customer.patienceSeconds - elapsedSeconds)
}

/**
 * 提供時に、来店順どおり(キューの先頭)だったかどうかで得点を決める。
 */
export function scoreForServing(servedCustomer, queue) {
  const isHeadOfQueue = queue.length > 0 && queue[0].id === servedCustomer.id
  return isHeadOfQueue ? SCORE_CORRECT_ORDER : SCORE_WRONG_ORDER
}

/**
 * スコアと★閾値(昇順3要素)から獲得★数(0〜3)を判定する。
 * バックエンドのScoreService.calculateStars と同じロジック。
 */
export function calculateStars(score, starThresholds) {
  let stars = 0
  for (const threshold of starThresholds) {
    if (score >= threshold) stars += 1
  }
  return stars
}

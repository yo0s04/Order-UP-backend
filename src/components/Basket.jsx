export default function Basket({ items, onDiscard }) {
  return (
    <div className="basket">
      <h3>かご</h3>
      {items.length === 0 && <p className="basket-empty">かごは空です</p>}
      <ul className="basket-items">
        {items.map((item, index) => (
          <li key={`${item}-${index}`}>
            <button
              className="basket-item"
              onClick={() => onDiscard(index)}
              title="クリックでゴミ箱へ"
            >
              {item} 🗑
            </button>
          </li>
        ))}
      </ul>
    </div>
  )
}

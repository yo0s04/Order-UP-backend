import { remainingPatience } from '../gameLogic.js'

export default function CustomerCard({ customer, order, now, isFirst, onServe }) {
  const remaining = remainingPatience(customer, now)
  const isUrgent = remaining <= 3

  return (
    <div className={`customer-card ${isFirst ? 'customer-first' : ''} ${isUrgent ? 'customer-urgent' : ''}`}>
      {isFirst && <div className="customer-badge">次の番</div>}
      <div className="customer-dish">{customer.dishName}</div>
      <ul className="customer-ingredients">
        {customer.ingredients.map((ing) => (
          <li key={ing}>{ing}</li>
        ))}
      </ul>
      <div className="customer-patience-bar-outer">
        <div
          className="customer-patience-bar-inner"
          style={{ width: `${(remaining / customer.patienceSeconds) * 100}%` }}
        />
      </div>
      <button className="serve-button" onClick={() => onServe(customer)}>
        提供する
      </button>
    </div>
  )
}

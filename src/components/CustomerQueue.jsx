import CustomerCard from './CustomerCard.jsx'

export default function CustomerQueue({ customers, now, onServe }) {
  return (
    <div className="customer-queue">
      {customers.length === 0 && <p className="queue-empty">お客さんを待っています…</p>}
      {customers.map((customer, index) => (
        <CustomerCard
          key={customer.id}
          customer={customer}
          now={now}
          isFirst={index === 0}
          onServe={onServe}
        />
      ))}
    </div>
  )
}

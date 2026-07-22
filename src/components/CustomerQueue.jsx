import React from 'react'
import customerSmile from '../assets/egao.png'
import customerAngry from '../assets/okoru.png'

export default function CustomerQueue({ customers, now, onServe }) {
  if (!customers || customers.length === 0) {
    return (
      <div className="customer-queue h-48 flex items-center justify-center">
        <p className="queue-empty text-amber-800">お客さんを待っています…</p>
      </div>
    )
  }

  return (
    <div className="flex gap-6 justify-center items-end px-4 z-10 relative">
      {customers.map((c) => {
        const elapsed = (now - c.arrivedAt) / 1000
        const remaining = Math.max(0, c.patienceSeconds - elapsed)
        const isAngry = remaining <= 3

        return (
          <div key={c.id} className="flex flex-col items-center flex-shrink-0">
            {/* 注文吹き出し（四角枠） */}
            <div className="bg-white border-2 border-amber-600 rounded-lg p-3 min-w-[140px] shadow-md mb-2">
              <h4 className="font-bold text-sm mb-1 text-amber-900">注文: {c.name || ''}</h4>
              <ul className="text-xs mb-3 space-y-1 text-amber-800 list-disc list-inside">
                {c.ingredients.map((ing, i) => (
                  <li key={i}>{ing}</li>
                ))}
              </ul>
              <button 
                onClick={() => onServe(c)}
                className="bg-green-600 hover:bg-green-700 text-white text-xs py-1.5 px-3 rounded font-bold w-full transition-colors shadow"
              >
                提供する
              </button>
            </div>

            {/* お客さん画像（下揃えで材料棚から頭が見えるように） */}
            <div className="w-28 h-20 overflow-hidden flex items-end justify-center">
              <img 
                src={isAngry ? customerAngry : customerSmile} 
                alt={isAngry ? "怒ったお客さん" : "笑顔のお客さん"} 
                className="w-28 h-28 object-contain object-bottom block translate-y-2"
              />
            </div>
          </div>
        )
      })}
    </div>
  )
}
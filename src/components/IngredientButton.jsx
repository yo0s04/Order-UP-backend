export default function IngredientButton({ name, onClick }) {
  return (
    <button className="ingredient-button" onClick={() => onClick(name)}>
      {name}
    </button>
  )
}

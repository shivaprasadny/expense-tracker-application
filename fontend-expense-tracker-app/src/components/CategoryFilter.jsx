function CategoryFilter({ categories, selected, onChange }) {
  return (
    <div className="category-filter">
      <button
        className={selected === "ALL" ? "chip chip-active" : "chip"}
        onClick={() => onChange("ALL")}
        type="button"
      >
        All
      </button>

      {categories.map((cat) => (
        <button
          key={cat}
          className={selected === cat ? "chip chip-active" : "chip"}
          type="button"
          onClick={() => onChange(cat)}
        >
          {cat}
        </button>
      ))}
    </div>
  );
}

export default CategoryFilter;

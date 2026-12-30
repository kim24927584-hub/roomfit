import "./Category.module.css";

function Category({ categories, activeCategory, setActiveCategory }) {
  return (
    <ul>
      {categories.map((category) => (
        <li key={category.name}>
          <button
            className={
              activeCategory === category.label
                ? "btnPrimarySmall"
                : "btnSecondary"
            }
            onClick={() => setActiveCategory(category.label)}
          >
            {category.label}
          </button>
        </li>
      ))}
    </ul>
  );
}

export default Category;

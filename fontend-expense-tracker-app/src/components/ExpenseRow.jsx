function ExpenseRow({ expense, onDelete }) {
  const { id, amount, expenseDate, categoryDto } = expense;

  const dateLabel = expenseDate
    ? new Date(expenseDate).toLocaleDateString()
    : "—";

  return (
    <div className="expense-row">
      <div className="expense-main">
        <div className="expense-title">
          <span className="expense-category">
            {categoryDto?.name || "Uncategorized"}
          </span>
          <span className="expense-date">{dateLabel}</span>
        </div>
      </div>
      <div className="expense-meta">
        <span className="expense-amount">${amount?.toFixed(2)}</span>
        <button
          className="btn-ghost"
          onClick={() => onDelete(id)}
          title="Delete"
        >
          ✕
        </button>
      </div>
    </div>
  );
}

export default ExpenseRow;

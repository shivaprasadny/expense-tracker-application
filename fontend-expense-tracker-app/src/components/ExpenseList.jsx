import ExpenseRow from "./ExpenseRow.jsx";

function ExpenseList({ expenses, onDelete }) {
  if (!expenses || expenses.length === 0) return null;

  return (
    <div className="expense-list">
      {expenses.map((expense) => (
        <ExpenseRow
          key={expense.id}
          expense={expense}
          onDelete={onDelete}
        />
      ))}
    </div>
  );
}

export default ExpenseList;

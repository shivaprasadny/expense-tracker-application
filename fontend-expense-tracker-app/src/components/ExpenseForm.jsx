import { useState } from "react";

function ExpenseForm({ onCreate }) {
  const [amount, setAmount] = useState("");
  const [date, setDate] = useState("");
  const [categoryName, setCategoryName] = useState("");
  const [submitting, setSubmitting] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!amount || !date || !categoryName) return;

    const expenseDto = {
      amount: parseFloat(amount),
      expenseDate: date, // ISO string is fine if backend expects LocalDate or String
      categoryDto: {
        id: null, // backend can resolve by name or ignore id
        name: categoryName.trim(),
      },
    };

    try {
      setSubmitting(true);
      await onCreate(expenseDto);
      setAmount("");
      setDate("");
      setCategoryName("");
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <form className="expense-form" onSubmit={handleSubmit}>
      <div className="form-group">
        <label>Amount ($)</label>
        <input
          type="number"
          step="0.01"
          min="0"
          value={amount}
          onChange={(e) => setAmount(e.target.value)}
          placeholder="e.g. 12.50"
          required
        />
      </div>

      <div className="form-group">
        <label>Date</label>
        <input
          type="date"
          value={date}
          onChange={(e) => setDate(e.target.value)}
          required
        />
      </div>

      <div className="form-group">
        <label>Category</label>
        <input
          type="text"
          value={categoryName}
          onChange={(e) => setCategoryName(e.target.value)}
          placeholder="e.g. Food, Rent, Travel"
          required
        />
      </div>

      <button className="btn-primary" type="submit" disabled={submitting}>
        {submitting ? "Saving..." : "Add Expense"}
      </button>
    </form>
  );
}

export default ExpenseForm;

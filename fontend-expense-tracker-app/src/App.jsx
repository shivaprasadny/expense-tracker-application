import { useEffect, useState } from "react";
import axios from "axios";
import ExpenseForm from "./components/ExpenseForm.jsx";
import ExpenseList from "./components/ExpenseList.jsx";
import CategoryFilter from "./components/CategoryFilter.jsx";

const API_BASE_URL = "http://localhost:9090/api";

function App() {
  const [expenses, setExpenses] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [selectedCategory, setSelectedCategory] = useState("ALL");

  // Load all expenses
  const fetchExpenses = async () => {
    try {
      setLoading(true);
      setError("");
      const res = await axios.get(`${API_BASE_URL}/expenses`);
      setExpenses(res.data || []);
    } catch (err) {
      console.error(err);
      setError("Failed to load expenses. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchExpenses();
  }, []);

  // Create new expense
   const handleCreateExpense = async (expenseDto) => {
    try {
      setError("");
      const res = await axios.post(`${API_BASE_URL}/expenses`, expenseDto);
      setExpenses((prev) => [res.data, ...prev]);
    } catch (err) {
      console.error("CREATE EXPENSE ERROR:", err.response?.status, err.response?.data);
      setError(
        err.response?.data?.message ||
          "Failed to create expense. Check your data and try again."
      );
    }
  };


  // Delete expense
  const handleDeleteExpense = async (id) => {
    if (!confirm("Are you sure you want to delete this expense?")) return;
    try {
      setError("");
      await axios.delete(`${API_BASE_URL}/expenses/${id}`);
      setExpenses((prev) => prev.filter((e) => e.id !== id));
    } catch (err) {
      console.error(err);
      setError("Failed to delete expense.");
    }
  };

  const filteredExpenses =
    selectedCategory === "ALL"
      ? expenses
      : expenses.filter(
          (e) =>
            e.categoryDto &&
            e.categoryDto.name &&
            e.categoryDto.name === selectedCategory
        );

  const totalAmount = filteredExpenses.reduce(
    (sum, e) => sum + (e.amount || 0),
    0
  );

  const uniqueCategories = [
    ...new Set(
      expenses
        .filter((e) => e.categoryDto && e.categoryDto.name)
        .map((e) => e.categoryDto.name)
    ),
  ];

  return (
    <div className="app-container">
      <header className="app-header">
        <h1>Expense Tracker</h1>
        <p className="subtitle">Track your daily spending in one clean view.</p>
      </header>

      <main className="app-main">
        <section className="left-panel">
          <div className="card">
            <h2>Add Expense</h2>
            <ExpenseForm onCreate={handleCreateExpense} />
          </div>
        </section>

        <section className="right-panel">
          <div className="card summary-card">
            <div className="summary-row">
              <div>
                <h2>Overview</h2>
                <p className="muted">
                  Filter by category and see your total spend.
                </p>
              </div>
              <div className="total-chip">
                <span>Total</span>
                <strong>${totalAmount.toFixed(2)}</strong>
              </div>
            </div>

            <CategoryFilter
              categories={uniqueCategories}
              selected={selectedCategory}
              onChange={setSelectedCategory}
            />
          </div>

          <div className="card">
            <h2>Recent Expenses</h2>
            {loading && <p>Loading expenses...</p>}
            {error && <p className="error-text">{error}</p>}
            {!loading && filteredExpenses.length === 0 && (
              <p className="muted">No expenses yet. Add your first one!</p>
            )}
            <ExpenseList
              expenses={filteredExpenses}
              onDelete={handleDeleteExpense}
            />
          </div>
        </section>
      </main>
    </div>
  );
}

export default App;

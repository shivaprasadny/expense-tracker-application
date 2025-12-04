package Backend.backed_expense_tracker_app.service;

import Backend.backed_expense_tracker_app.dto.ExpenseDto;

import java.util.List;

public interface ExpenseService {

    ExpenseDto createExpenses(ExpenseDto expenseDto);

    ExpenseDto getExpenseById(Long expenseId);

    List<ExpenseDto> getAllExpense();

    ExpenseDto updateExpense(Long expenseId, ExpenseDto expenseDto);

    void deleteExpense(Long expenseId);
}

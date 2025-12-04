package Backend.backed_expense_tracker_app.service.impl;

import Backend.backed_expense_tracker_app.dto.ExpenseDto;
import Backend.backed_expense_tracker_app.entity.Category;
import Backend.backed_expense_tracker_app.entity.Expense;
import Backend.backed_expense_tracker_app.exceptions.ResourceNotFoundException;
import Backend.backed_expense_tracker_app.mapper.CategoryMapper;
import Backend.backed_expense_tracker_app.mapper.ExpenseMapper;
import Backend.backed_expense_tracker_app.repository.CategoryRepository;
import Backend.backed_expense_tracker_app.repository.ExpenseRepository;
import Backend.backed_expense_tracker_app.service.ExpenseService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class ExpenseServiceImpl implements ExpenseService {

    // inject ExpenseRepository using constructor based DI
private ExpenseRepository expenseRepository;

private CategoryRepository categoryRepository;

    @Override
    public ExpenseDto createExpenses(ExpenseDto expenseDto) {


        // Convert ExpenseDto to Expense entity

      Expense expense = ExpenseMapper.mapToExpense(expenseDto);

      // save expense entity to database
        Expense savedExpense = expenseRepository.save(expense);

        // convert saved expense entity into ExpenseDto

        return ExpenseMapper.mapToExpenseDto(savedExpense);
    }

    @Override
    public ExpenseDto getExpenseById(Long expenseId) {

        // get expense entity from the database using expense id
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("expense not found with id: " + expenseId));

        // convert expense entity to ExpenseDto
        return ExpenseMapper.mapToExpenseDto(expense);
    }

    @Override
    public List<ExpenseDto> getAllExpense() {
        List<Expense>expenses = expenseRepository.findAll();
        return expenses.stream().map(expense -> ExpenseMapper.mapToExpenseDto(expense))
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseDto updateExpense(Long expenseId, ExpenseDto expenseDto) {
        // get expense entity from the database by  category id

        Expense expense =    expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + expenseId));
// update the expense entity object and save to database table
        expense.setAmount(expenseDto.amount());

        // update expanse date
        expense.setExpenseDate(expenseDto.expenseDate());

        //update category
        if(expenseDto.categoryDto() != null){

            // get the category entity by id

           Category category =  categoryRepository.findById(expenseDto.categoryDto().id()).orElseThrow(() -> new RuntimeException("Category not found with id: " + expenseDto.categoryDto().id()));
expense.setCategory(category);
        }


        Expense updatedExpense = expenseRepository.save(expense); // performs update operation

        // convert expense entity into ExpenseDto

        return ExpenseMapper.mapToExpenseDto(updatedExpense);
    }

    @Override
    public void deleteExpense(Long expenseId) {

        // check if an expense with given if exists in a database

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + expenseId));

        expenseRepository.delete(expense);
    }
}

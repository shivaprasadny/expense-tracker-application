package Backend.backed_expense_tracker_app.controller;


import Backend.backed_expense_tracker_app.dto.CategoryDto;
import Backend.backed_expense_tracker_app.dto.ExpenseDto;
import Backend.backed_expense_tracker_app.entity.Category;
import Backend.backed_expense_tracker_app.entity.Expense;
import Backend.backed_expense_tracker_app.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(

        name= "CRUD REST APIs for Expense Resource",
        description = "CRUD REST APIs for Expense Resource - Create Expense" +
                "Update Expense, Read Expense, and Delete Expense"

)
@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
@RestController
@RequestMapping("/api/expenses") // base URI
public class ExpenseController {




    // inject the ExpenseService using constructor based DI.

private ExpenseService expenseService;



    @Operation(
            summary = "Create Expense REST API",
            description = "Create Expense REST API to save a expense into database"

    )

    @ApiResponse(
            responseCode = "201",
            description = "HTTP STATUS 201 CREATED"

    )
// Build create expense Rest API
    @PostMapping
    public ResponseEntity<ExpenseDto> createExpense(@RequestBody ExpenseDto expenseDto){
        ExpenseDto savedExpense = expenseService.createExpenses(expenseDto);

        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get Expense REST API",
            description = "Get Expense REST API to  Get a expense from the database"

    )

    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )


    // Build get expense by id Rest Api
@GetMapping("{id}")
    public ResponseEntity<ExpenseDto> getExpenseById(@PathVariable("id") Long expenseId){
        ExpenseDto expense = expenseService.getExpenseById(expenseId);

        return ResponseEntity.ok(expense);
    }

    @Operation(
            summary = "Get All Expenses REST API",
            description = "Get All Expenses REST API to  Get All a expenses from the database"

    )

    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )


    // Build Get All Expense Rest API
    @GetMapping
    public ResponseEntity<List<ExpenseDto>> getAllExpense(){
        List<ExpenseDto> expenses = expenseService.getAllExpense();
        return ResponseEntity.ok(expenses);
    }

    @Operation(
            summary = "Update Expense REST API",
            description = "Update Expense REST API to update an existing expense in database"

    )

    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )


    // Build update Expense  REST API
    @PutMapping("{id}")
    public ResponseEntity<ExpenseDto> updateExpense(@PathVariable("id") Long expenseId, @RequestBody  ExpenseDto expenseDto){

        ExpenseDto updatedExpense = expenseService.updateExpense(expenseId, expenseDto);
        return ResponseEntity.ok(updatedExpense);
    }

    @Operation(
            summary = "Delete Expense REST API",
            description = "Delete Expense REST API to delete an existing expense from database"

    )

    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )


    //Build delete Expense REST API
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable("id") Long expenseId){
        expenseService.deleteExpense(expenseId);

        return ResponseEntity.ok("Expense deleted successfully. ");
    }


}

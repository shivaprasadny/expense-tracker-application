package Backend.backed_expense_tracker_app.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;


@Schema(
        description = "E DTO (Data Transfer Object) to" +
                "transfer the data between client and server"
)
public record ExpenseDto(
        Long id,


        @Schema(
             description = "Expense amount"
        )


        BigDecimal amount,

        @Schema(
                description = "Expense created date"
        )
        java.time.LocalDate expenseDate,

        @Schema(
                description = "Associated Expense category"
        )
        CategoryDto categoryDto
) {
}

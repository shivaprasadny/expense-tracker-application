package Backend.backed_expense_tracker_app;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@OpenAPIDefinition(
        info = @Info(
                title = "Expense Tracker REST API Documentation",
                description = "Expense Tracker REST API Documentation",
                version = "v1.0",
                contact = @Contact(
                        name = "shiva",
                        email = "shvia@gmail.com",
                        url = "sample"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "sample"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description =  "Expense Tracker REST API Documentation for Developers",
                url = "sample"
        )

)
@SpringBootApplication
public class BackedExpenseTrackerAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackedExpenseTrackerAppApplication.class, args);
	}

}

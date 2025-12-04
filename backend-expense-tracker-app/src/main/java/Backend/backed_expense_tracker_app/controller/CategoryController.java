package Backend.backed_expense_tracker_app.controller;

import Backend.backed_expense_tracker_app.dto.CategoryDto;
import Backend.backed_expense_tracker_app.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(

        name= "CRUD REST APIs for category Resource",
        description = "CRUD REST APIs for Category Resource - Create Category" +
                "Update Category, Get Category, and Delete Category"

)


@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
@RestController
@RequestMapping("/api/categories")  //  Define the base URL

public class CategoryController {


    private CategoryService categoryService;


    @Operation(
summary = "Create Category REST API",
            description = "Create Category REST API to save category into database"

    )

    @ApiResponse(
            responseCode = "201",
            description = "HTTP STATUS 201 CREATED"

    )
    // Build create category Rest API
    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(
            @RequestBody CategoryDto categoryDto
    ){

        CategoryDto category = categoryService.createCategory(categoryDto);

        return new ResponseEntity<>(category, HttpStatus.CREATED);

    }

    @Operation(
            summary = "Get Category REST API",
            description = "Get Category REST API to  Get  category from the database"

    )

    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )
    //Build get category by id Rest API
@GetMapping("{id}")
    public ResponseEntity<CategoryDto> getCategoryById(@PathVariable("id") Long categoryId){
        CategoryDto category = categoryService.getCategoryById(categoryId);
        return ResponseEntity.ok(category);
    }

    @Operation(
            summary = "Get All Categories REST API",
            description = "Get All Categories REST API to  Get all categories from the database"

    )

    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )

    // Build Get All Categories Rest API
@GetMapping
    public ResponseEntity<List<CategoryDto>> getAllCategories(){
        List<CategoryDto> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }


    @Operation(
            summary = "Update Category REST API",
            description = "Update Category REST API to category from the database"

    )

    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )


    // Build update category  REST API
@PutMapping("{id}")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable("id") Long categoryId, @RequestBody  CategoryDto categoryDto){

        CategoryDto updatedCategory = categoryService.updateCategory(categoryId, categoryDto);
        return ResponseEntity.ok(updatedCategory);
    }
    @Operation(
            summary = "Delete Category REST API",
            description = "Delete Category REST API to delete category from the database"

    )

    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )



    //Build delete category REST API
@DeleteMapping("{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable("id") Long categoryId){
        categoryService.deleteCategory(categoryId);

        return ResponseEntity.ok("Category deleted successfully. ");
    }

}

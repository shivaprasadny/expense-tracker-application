package Backend.backed_expense_tracker_app.mapper;

import Backend.backed_expense_tracker_app.dto.CategoryDto;
import Backend.backed_expense_tracker_app.entity.Category;


// Map Category  to Category entity
public class CategoryMapper {
    public static Category mapToCategory(CategoryDto categoryDto){
        return new Category(
               categoryDto.id(),
                categoryDto.name()
        );
    }

// Map Category entity to CategoryDto
    public static CategoryDto mapTpcategoryDto(Category category){

        return new CategoryDto(
                category.getId(),
                category.getName()
        );
    }





}

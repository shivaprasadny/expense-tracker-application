package Backend.backed_expense_tracker_app.service.impl;

import Backend.backed_expense_tracker_app.dto.CategoryDto;
import Backend.backed_expense_tracker_app.entity.Category;
import Backend.backed_expense_tracker_app.exceptions.ResourceNotFoundException;
import Backend.backed_expense_tracker_app.mapper.CategoryMapper;
import Backend.backed_expense_tracker_app.repository.CategoryRepository;
import Backend.backed_expense_tracker_app.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {


    private CategoryRepository categoryRepository;





    @Override
    public CategoryDto createCategory(CategoryDto categoryDto){


        // convert CategoryDto to Category entity

        Category category = CategoryMapper.mapToCategory(categoryDto);

        // save category objet into database table - categories

        Category savedCategory = categoryRepository.save(category);

        // convert savedCategory to CategoryDto


        return CategoryMapper.mapTpcategoryDto(savedCategory);
    }

    @Override
    public CategoryDto getCategoryById(Long categoryId) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));

        return CategoryMapper.mapTpcategoryDto(category);
    }

    @Override
    public List<CategoryDto> getAllCategories() {

      List<Category> categories =  categoryRepository.findAll();
      return categories.stream().map(category -> CategoryMapper.mapTpcategoryDto(category))
              .collect(Collectors.toList());

    }

    @Override
    public CategoryDto updateCategory(Long categoryId, CategoryDto categoryDto) {


        // get category entity from the database by  category id

     Category category =    categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));
// update the category entity object and save to database table
        category.setName(categoryDto.name());
        Category updatedCategory = categoryRepository.save(category); // performs update operation

        return CategoryMapper.mapTpcategoryDto(updatedCategory);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        // check if a category with given if exists in a database

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));

        categoryRepository.delete(category);
    }
}

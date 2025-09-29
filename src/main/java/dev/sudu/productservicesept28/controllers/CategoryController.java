package dev.sudu.productservicesept28.controllers;

import dev.sudu.productservicesept28.dtos.CategoryResponseDto;
import dev.sudu.productservicesept28.models.Category;
import dev.sudu.productservicesept28.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/{categoryId}")
    public CategoryResponseDto getCategoryById(@PathVariable("categoryId") Long categoryId) {
        Category category = categoryService.getCategoryById(categoryId);
        return CategoryResponseDto.from(category);
    }

    @PostMapping("/{name}")
    public CategoryResponseDto createCategory(@PathVariable("name") String name) {
        Category category = categoryService.createCategory(name);
        return CategoryResponseDto.from(category);
    }

    @PatchMapping("/{categoryId}/{name}")
    public CategoryResponseDto updateCategory(@PathVariable("categoryId") Long categoryId, @PathVariable("name") String name) {
        Category category = categoryService.updateCategory(categoryId, name);
        return CategoryResponseDto.from(category);
    }

    @GetMapping("/{pageNumber}/{pageSize}")
    public Page<Category> getAllCategories(@PathVariable("pageNumber") Integer pageNumber, @PathVariable("pageSize") Integer pageSize) {
        return categoryService.getAllCategories(pageNumber, pageSize);
    }

    @DeleteMapping("/{categoryId}")
    public CategoryResponseDto deleteCategory(@PathVariable("categoryId") Long categoryId) {
        Category category = categoryService.deleteCategory(categoryId);
        return CategoryResponseDto.from(category);
    }
}

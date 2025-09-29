package dev.sudu.productservicesept28.services;

import dev.sudu.productservicesept28.models.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {

    Category getCategoryById(Long categoryId);

    Category createCategory(String name);

    Category updateCategory(Long categoryId, String name);

    Page<Category> getAllCategories(Integer pageNumber, Integer pageSize);

    Category deleteCategory(Long categoryId);
}

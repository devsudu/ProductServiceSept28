package dev.sudu.productservicesept28.services;

import dev.sudu.productservicesept28.models.Category;
import dev.sudu.productservicesept28.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Override
    public Category getCategoryById(Long categoryId) {
        if(categoryId==null){
            throw new IllegalArgumentException("Category id cannot be null");
        }

        Optional<Category> fetchedCategory = categoryRepository.findById(categoryId);
        if(fetchedCategory.isEmpty()){
            throw new IllegalArgumentException("Category not found");
        }
        return fetchedCategory.get();
    }

    @Override
    public Category createCategory(String name) {
        if(name == null){
            throw new IllegalArgumentException("Category name cannot be null");
        }

        Optional<Category> fetchedCategory = categoryRepository.findByName(name);
        if(fetchedCategory.isPresent()){
            throw new IllegalArgumentException("Category with name "+ name +" already exists");
        }

        return categoryRepository.save(Category.builder().categoryId(null).name(name).build());
    }

    @Override
    public Category updateCategory(Long categoryId, String name) {
        if(categoryId == null) {
            throw new IllegalArgumentException("Category id cannot be null");
        }

        if(name == null){
            throw new IllegalArgumentException("Category name cannot be null");
        }

        Optional<Category> fetchedCategory = categoryRepository.findByName(name);
        if(fetchedCategory.isPresent()){
            throw new IllegalArgumentException("Category with name "+ name +" already exists");
        }

        Optional<Category> fetchedCategory1 = categoryRepository.findById(categoryId);
        if(fetchedCategory1.isEmpty()){
            throw new IllegalArgumentException("Category with id "+ categoryId +" not found");
        }

        return categoryRepository.save(Category.builder().categoryId(categoryId).name(name).build());
    }

    @Override
    public Page<Category> getAllCategories(Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return categoryRepository.findAll(pageable);
    }

    @Override
    public Category deleteCategory(Long categoryId) {
        if(categoryId == null) {
            throw new IllegalArgumentException("Category id cannot be null");
        }

        Optional<Category> fetchedCategory = categoryRepository.findById(categoryId);
        if(fetchedCategory.isEmpty()){
            throw new IllegalArgumentException("Category with id "+ categoryId +" does not exists");
        }

        categoryRepository.deleteById(categoryId);
        return fetchedCategory.get();
    }
}

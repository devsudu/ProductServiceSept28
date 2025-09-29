package dev.sudu.productservicesept28.services;

import dev.sudu.productservicesept28.models.Category;
import dev.sudu.productservicesept28.models.Product;
import dev.sudu.productservicesept28.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product createProduct(String name, String description, Double mrp, Double sellingPrice, List<String> images, Long categoryId, String categoryName) {
        Optional<Product> fetchedProduct = productRepository.findByName(name);
        if (fetchedProduct.isPresent()) {
            throw new RuntimeException("Product already exists");
        }

        return productRepository.save(Product.builder().name(name).description(description).mrp(mrp).sellingPrice(sellingPrice).images(images).category(Category.builder().categoryId(categoryId).name(categoryName).build()).build());
    }

    @Override
    public Product getProductById(Long productId) {
        if(productId == null) {
            throw new RuntimeException("Product id is null");
        }

        Optional<Product> fetchedProduct = productRepository.findById(productId);

        if(fetchedProduct.isEmpty()) {
            throw new RuntimeException("Product does not exist");
        }
        return fetchedProduct.get();
    }

    @Override
    public Product updateProductNameById(Long productId, String productName) {
        if(productId == null) {
            throw new RuntimeException("Product id is null");
        }
        if(productName == null) {
            throw new RuntimeException("Product name is null");
        }

        Optional<Product> fetchedProduct = productRepository.findById(productId);
        if(fetchedProduct.isEmpty()) {
            throw new RuntimeException("Product does not exist");
        }

        Product productToSave = fetchedProduct.get();
        productToSave.setName(productName);
        return productRepository.save(productToSave);
    }

    @Override
    public Product updateProductDescriptionById(Long productId, String productDescription) {
        if(productId == null) {
            throw new RuntimeException("Product id is null");
        }
        if(productDescription == null) {
            throw new RuntimeException("Product description is null");
        }

        Optional<Product> fetchedProduct = productRepository.findById(productId);
        if(fetchedProduct.isEmpty()) {
            throw new RuntimeException("Product does not exist");
        }

        Product productToSave = fetchedProduct.get();
        productToSave.setDescription(productDescription);
        return productRepository.save(productToSave);
    }

    @Override
    public Product updateProductPriceById(Long productId, Double mrp, Double sellingPrice) {
        if(productId == null) {
            throw new RuntimeException("Product id is null");
        }
        if(mrp == null) {
            throw new RuntimeException("Product mrp is null");
        }

        Optional<Product> fetchedProduct = productRepository.findById(productId);
        if(fetchedProduct.isEmpty()) {
            throw new RuntimeException("Product does not exist");
        }

        Product productToSave = fetchedProduct.get();
        productToSave.setMrp(mrp);
        productToSave.setSellingPrice(sellingPrice);
        return productRepository.save(productToSave);
    }

    @Override
    public Product updateProductCategoryById(Long productId, Long categoryId) {
        if(productId == null) {
            throw new RuntimeException("Product id is null");
        }
        if(categoryId == null) {
            throw new RuntimeException("categoryId is null");
        }

        Optional<Product> fetchedProduct = productRepository.findById(productId);
        if(fetchedProduct.isEmpty()) {
            throw new RuntimeException("Product does not exist");
        }

        Product productToSave = fetchedProduct.get();
        productToSave.setCategory(Category.builder().categoryId(categoryId).name(productToSave.getName()).build());
        return productRepository.save(productToSave);
    }

    @Override
    public Page<Product> getAllProducts(Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return productRepository.findAll(pageable);
    }

    @Override
    public Product deleteProductById(Long productId) {
        if(productId == null) {
            throw new RuntimeException("Product id is null");
        }

        Optional<Product> fetchedProduct = productRepository.findById(productId);
        if(fetchedProduct.isEmpty()) {
            throw new RuntimeException("Product does not exist");
        }
        productRepository.delete(fetchedProduct.get());
        return fetchedProduct.get();
    }
}

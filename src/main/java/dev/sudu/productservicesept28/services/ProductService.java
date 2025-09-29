package dev.sudu.productservicesept28.services;

import dev.sudu.productservicesept28.models.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    Product createProduct(String name, String description, Double price, Double sellingPrice, List<String> images, Long categoryId, String categoryName);

    Product getProductById(Long productId);

    Product updateProductNameById(Long productId, String productName);

    Product updateProductDescriptionById(Long productId, String productDescription);

    Product updateProductPriceById(Long productId, Double mrp, Double sellingPrice);

//    Product updateProductImagesById(Long productId, String productName);

    Product updateProductCategoryById(Long productId, Long categoryId);

    Page<Product> getAllProducts(Integer pageNumber, Integer pageSize);

    Product deleteProductById(Long productId);
}

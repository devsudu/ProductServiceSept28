package dev.sudu.productservicesept28.controllers;

import dev.sudu.productservicesept28.dtos.ProductRequestDto;
import dev.sudu.productservicesept28.dtos.ProductResponseDto;
import dev.sudu.productservicesept28.models.Product;
import dev.sudu.productservicesept28.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ProductResponseDto createProduct(@RequestBody ProductRequestDto productRequestDto) {
        Product product = productService.createProduct(productRequestDto.getName(), productRequestDto.getDescription(), productRequestDto.getMrp(), productRequestDto.getSellingPrice(), productRequestDto.getImageUrl(), productRequestDto.getCategoryId(), productRequestDto.getCategory());
        return ProductResponseDto.from(product);
    }

    @GetMapping("/{productId}")
    public ProductResponseDto getProductById(@PathVariable("productId") Long productId) {
        Product product = productService.getProductById(productId);
        return ProductResponseDto.from(product);
    }

    @PatchMapping("/name/{productId}/{productName}")
    public ProductResponseDto updateProductNameById(@PathVariable("productId")Long productId, @PathVariable("productName") String productName) {
        Product product = productService.updateProductNameById(productId, productName);
        return ProductResponseDto.from(product);
    }

    @PatchMapping("/description/{productId}/{productDescription}")
    public ProductResponseDto updateProductDescriptionById(@PathVariable("productId") Long productId, @PathVariable("productDescription") String productDescription) {
        Product product = productService.updateProductDescriptionById(productId, productDescription);
        return ProductResponseDto.from(product);
    }

    @PatchMapping("/price/{productId}/{mrp}/{sellingPrice}")
    public ProductResponseDto updateProductPriceById(@PathVariable("productId") Long productId, @PathVariable("mrp") Double mrp, @PathVariable("sellingPrice") Double sellingPrice) {
        Product product = productService.updateProductPriceById(productId, mrp, sellingPrice);
        return ProductResponseDto.from(product);
    }

    @PatchMapping("/category/{productId}/{categoryId}")
    public ProductResponseDto updateProductCategoryById(@PathVariable("productId") Long productId, @PathVariable("categoryId") Long categoryId) {
        Product product = productService.updateProductCategoryById(productId, categoryId);
        return ProductResponseDto.from(product);
    }

    @GetMapping("/{pageNumber}/{pageSize}")
    public Page<Product> getAllProducts(@PathVariable("pageNumber") Integer pageNumber, @PathVariable("pageSize") Integer pageSize) {
        return productService.getAllProducts(pageNumber, pageSize);
    }

    @DeleteMapping("/{productId}")
    public ProductResponseDto deleteProductById(@PathVariable("productId") Long productId) {
        Product product = productService.deleteProductById(productId);
        return ProductResponseDto.from(product);
    }
}

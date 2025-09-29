package dev.sudu.productservicesept28.dtos;

import dev.sudu.productservicesept28.models.Category;
import dev.sudu.productservicesept28.models.Product;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private Double mrp;
    private Double sellingPrice;
    private List<String> imageUrl;
    private Category category;

    public static ProductResponseDto from(Product product) {
        if(product == null) return null;

        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(product.getId());
        productResponseDto.setName(product.getName());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setMrp(product.getMrp());
        productResponseDto.setSellingPrice(product.getSellingPrice());
        productResponseDto.setImageUrl(product.getImages());
        productResponseDto.setCategory(product.getCategory());
        return productResponseDto;
    }
}

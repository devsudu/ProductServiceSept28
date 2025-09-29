package dev.sudu.productservicesept28.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductRequestDto {
    private String name;
    private String description;
    private Double mrp;
    private Double sellingPrice;
    private List<String> imageUrl;
    private Long categoryId;
    private String category;
}

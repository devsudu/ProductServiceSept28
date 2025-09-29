package dev.sudu.productservicesept28.dtos;

import dev.sudu.productservicesept28.models.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryResponseDto {
    private Long id;
    private String name;

    public static CategoryResponseDto from(Category category) {
        if(category == null) return null;

        CategoryResponseDto categoryResponseDto = new CategoryResponseDto();
        categoryResponseDto.id = category.getId();
        categoryResponseDto.name = category.getName();
        return categoryResponseDto;
    }
}

package dev.sudu.productservicesept28.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.Assert;

@Getter
@Setter
@Entity
public class Category extends BaseModel {
    private String name;

    public Category() {}

    public Category(CategoryBuilder categoryBuilder) {
        Assert.hasText(categoryBuilder.getName(), "Name cannot be empty");
        this.name = categoryBuilder.getName();
        super.setId(categoryBuilder.getCategoryId());
    }

    public static CategoryBuilder builder() {
        return new CategoryBuilder();
    }

    public static class CategoryBuilder {
        private Long categoryId;
        private String name;

        public CategoryBuilder() {}

        public Long getCategoryId() {
            return categoryId;
        }

        public CategoryBuilder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public CategoryBuilder name(String name) {
            this.name = name;
            return this;
        }

        public String getName() {
            return name;
        }

        public Category build() {
            return new Category(this);
        }
    }
}

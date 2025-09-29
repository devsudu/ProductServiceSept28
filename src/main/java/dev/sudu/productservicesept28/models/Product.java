package dev.sudu.productservicesept28.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Cascade;
import org.springframework.util.Assert;

import java.util.List;

@Getter
@Setter
@Entity
public class Product extends BaseModel {
    private String name;
    private String description;
    private Double mrp;
    private Double sellingPrice;
    private List<String> images;
    @ManyToOne(cascade = CascadeType.DETACH)
    private Category category;

    // Product Category ==> M:1
    //     1      1
    //     M      1

    public Product() {}

    public Product(ProductBuilder productBuilder) {
        Assert.hasText(productBuilder.getName(), "Product name cannot be empty");
        Assert.hasText(productBuilder.getDescription(), "Product description cannot be empty");
//        if(productBuilder.getImages().isEmpty()){
//            throw new IllegalArgumentException("Product images cannot be empty");
//        }
        this.name = productBuilder.getName();
        this.description = productBuilder.getDescription();
        this.mrp = productBuilder.getMrp();
        this.sellingPrice = productBuilder.getSellingPrice();
        this.images = productBuilder.getImages();
        this.category = productBuilder.getCategory();
    }

    public static ProductBuilder builder() {
        return new ProductBuilder();
    }

    public static class ProductBuilder {
        private String name;
        private String description;
        private Double mrp;
        private Double sellingPrice;
        private List<String> images;
        private Category category;

        public String getName() {
            return name;
        }

        public ProductBuilder name(String name) {
            this.name = name;
            return this;
        }

        public String getDescription() {
            return description;
        }

        public ProductBuilder description(String description) {
            this.description = description;
            return this;
        }

        public Double getMrp() {
            return mrp;
        }

        public ProductBuilder mrp(Double mrp) {
            this.mrp = mrp;
            return this;
        }

        public Double getSellingPrice() {
            return sellingPrice;
        }

        public ProductBuilder sellingPrice(Double sellingPrice) {
            this.sellingPrice = sellingPrice;
            return this;
        }

        public List<String> getImages() {
            return images;
        }

        public ProductBuilder images(List<String> images) {
            this.images = images;
            return this;
        }

        public Category getCategory() {
            return category;
        }

        public ProductBuilder category(Category category) {
            this.category = category;
            return this;
        }

        public Product build() {
            return new Product(this);
        }
    }
}

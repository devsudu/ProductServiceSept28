package dev.sudu.productservicesept28;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ProductServiceSept28Application {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceSept28Application.class, args);
    }

}

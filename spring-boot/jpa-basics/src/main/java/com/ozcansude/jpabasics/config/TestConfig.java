package com.ozcansude.jpabasics.config;

import com.ozcansude.jpabasics.model.Category;
import com.ozcansude.jpabasics.model.Product;
import com.ozcansude.jpabasics.repository.CategoryRepository;
import com.ozcansude.jpabasics.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;


@Configuration
public class TestConfig {

    @Bean
    public CommandLineRunner testRunner(
            ProductRepository productRepository,
            CategoryRepository categoryRepository) {
//        Category category1 = new Category("Electronics");
//        Category category2 = new Category("Clothing");
//        Category category3 = new Category("Gaming");
//        Category category4 = new Category("Home & Living");
//        Category category5 = new Category("Sports");

//        categoryRepository.save(category1);
//        categoryRepository.save(category2);
//        categoryRepository.save(category3);
//        categoryRepository.save(category4);
//        categoryRepository.save(category5);

        Category category1 = categoryRepository.findById(1L)
                .orElseThrow();
        Category category2 = categoryRepository.findById(2L)
                .orElseThrow();
        Category category3 = categoryRepository.findById(3L)
                .orElseThrow();
        Category category4 = categoryRepository.findById(4L)
                .orElseThrow();
        Category category5 = categoryRepository.findById(5L)
                .orElseThrow();

        return args -> {
            Product product1 = new Product(
                "Game Keyboard",
                    new BigDecimal("2500.00"),
                    7,
                    category1
            );
            Product product2 = new Product(
                    "Game Mouse",
                    new BigDecimal("1750.00"),
                    41,
                    category1
            );
            Product product3 = new Product(
                    "Game Monitor",
                    new BigDecimal("95000.00"),
                    9,
                    category1
            );
            Product product4 = new Product(
                    "PlayStation 5",
                    new BigDecimal("28000.00"),
                    15,
                    category3
            );
            Product product5 = new Product(
                    "Coffee Machine",
                    new BigDecimal("18000.00"),
                    20,
                    category4
            );
            Product product6 = new Product(
                    "Running Shoes",
                    new BigDecimal("6000.00"),
                    30,
                    category5
            );
            Product product7 = new Product(
                    "Jacket",
                    new BigDecimal("5000.00"),
                    46,
                    category2
            );
            Product product8 = new Product(
                    "PlayStation 5",
                    new BigDecimal("28000.00"),
                    10,
                    category3
            );
            Product product9 = new Product(
                    "Office Chair",
                    new BigDecimal("13000.00"),
                    17,
                    category4
            );
            Product product10 = new Product(
                    "Macbook Pro",
                    new BigDecimal("120000.00"),
                    34,
                    category1
            );
            List<Product> products = List.of(product1,product2,product3, product4, product5, product6, product7, product8, product9, product10);
            productRepository.saveAll(products);

//            System.out.println(savedProduct1.getId() +" - "+savedProduct1.getName());
//            System.out.println(savedProduct2.getId() +" - "+savedProduct2.getName());
//            System.out.println(savedProduct3.getId() +" - "+savedProduct3.getName());
//
//            product1.setStock(50);
//
//            productRepository.save(product1);


//            Optional<Product> product = productRepository.findById(11L);
//            if(product.isPresent()){
//               Product foundProduct = product.get();
//               System.out.println(foundProduct);
//            }
//
//            Optional<Product> product11 = productRepository.findById(99999L);
//            if(product11.isEmpty()){
//                System.out.println("Product not found");
//            }
//
//            Product foundProduct = productRepository.findById(10L)
//                    .orElseThrow( () -> new RuntimeException("Product not found"));
//            System.out.println(foundProduct.getPrice());
//
//            Optional<Product> product12 = productRepository.findById(1L);
//            product12.ifPresent(p -> System.out.println(p.getName()));

//            Product foundProduct3 = productRepository.findById(99999L)
//                    .orElseThrow(() -> new RuntimeException("Product not found"));

//            List<Product> products = productRepository.findAll();
//            System.out.println(products);

//            productRepository.deleteById(13L);


        };
    }
}
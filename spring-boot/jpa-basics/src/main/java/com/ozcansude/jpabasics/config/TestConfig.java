package com.ozcansude.jpabasics.config;

import com.ozcansude.jpabasics.model.Product;
import com.ozcansude.jpabasics.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Configuration
public class TestConfig {

    @Bean
    public CommandLineRunner testRunner(
            ProductRepository productRepository) {

        return args -> {
            Product product1 = new Product(
                "Keyboard",
                    new BigDecimal("1500.00"),
                    10
            );
            Product product2 = new Product(
                    "Mouse",
                    new BigDecimal("750.00"),
                    25
            );
            Product product3 = new Product(
                    "Monitor",
                    new BigDecimal("85000.00"),
                    5
            );

//            Product savedProduct1 =productRepository.save(product1);
//            Product savedProduct2 =productRepository.save(product2);
//            Product savedProduct3 =productRepository.save(product3);
//
//
//            System.out.println(savedProduct1.getId() +" - "+savedProduct1.getName());
//            System.out.println(savedProduct2.getId() +" - "+savedProduct2.getName());
//            System.out.println(savedProduct3.getId() +" - "+savedProduct3.getName());
//
//            product1.setStock(50);
//
//            productRepository.save(product1);


            Optional<Product> product = productRepository.findById(11L);
            if(product.isPresent()){
               Product foundProduct = product.get();
               System.out.println(foundProduct);
            }

            Optional<Product> product4 = productRepository.findById(99999L);
            if(product4.isEmpty()){
                System.out.println("Product not found");
            }

            Product foundProduct = productRepository.findById(10L)
                    .orElseThrow( () -> new RuntimeException("Product not found"));
            System.out.println(foundProduct.getPrice());

            Optional<Product> product5 = productRepository.findById(1L);
            product5.ifPresent(p -> System.out.println(p.getName()));

//            Product foundProduct3 = productRepository.findById(99999L)
//                    .orElseThrow(() -> new RuntimeException("Product not found"));

            List<Product> products = productRepository.findAll();
            System.out.println(products);

//            productRepository.deleteById(13L);


        };
    }
}
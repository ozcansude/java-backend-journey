package com.ozcansude.jpabasics.service;

import com.ozcansude.jpabasics.model.Category;
import com.ozcansude.jpabasics.model.Product;
import com.ozcansude.jpabasics.repository.CategoryRepository;
import com.ozcansude.jpabasics.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

public class ProductService {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product addProduct(Product product){
        if(product.getName() == null || product.getName().isBlank()){
            throw new IllegalArgumentException("Product name cannot be blank");
        } else if (product.getStock()<=0 ) {
            throw new IllegalArgumentException("Product stock cannot be zero or negative");
        }
        return productRepository.save(product);
    }

    public Product getProductById(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow();
        return product;
    }

    public List<Product> getAllProducts(){
        List<Product> products = productRepository.findAll();
        return products;
    }

    public Product updateProductCategory(Long id, Category category){
        Category category1 = categoryRepository
                .findByName(category.getName())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = productRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setCategory(category1);
        productRepository.save(product);

        return product;
    }

}

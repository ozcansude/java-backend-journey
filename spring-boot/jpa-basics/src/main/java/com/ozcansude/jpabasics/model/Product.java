package com.ozcansude.jpabasics.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(
            name ="product_name",
            nullable = false,
            length = 100)
    private String name;
    @Column(
            name="product_price",
            nullable = false,
            precision = 10,
    scale = 2
    )
    private BigDecimal price;
    @Column(
            name = "stock",
            nullable = false
    )
    private int stock;
    @ManyToOne(optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    public Product(){

    }
    public Product(String name, BigDecimal price, int stock, Category category){
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.setCategory(category);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    @Override
    public String toString(){
        return this.getId()+"\n"+this.getName()+"\n"+this.getPrice()+"\n"+this.getStock();
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}

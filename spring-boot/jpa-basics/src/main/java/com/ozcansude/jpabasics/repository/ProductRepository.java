package com.ozcansude.jpabasics.repository;

import com.ozcansude.jpabasics.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository  extends JpaRepository<Product,Long> {
}

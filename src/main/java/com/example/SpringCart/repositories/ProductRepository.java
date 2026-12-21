package com.example.SpringCart.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringCart.schema.Product;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{


    
}

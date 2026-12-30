package com.example.SpringCart.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.SpringCart.schema.Product;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
     
        List<Product> findByCategory(String category);

        @Query(nativeQuery = true , value = "SELECT DISTINCT category FROM products")
        List<String> findAllCategories();


        @Query(
                nativeQuery = true , value = "SELECT OIN categories c on p.category_id = c.id where p.id = :id"
        )
        List<Product> findProductWithDetailsById(@Param("id") Long id);
    
}

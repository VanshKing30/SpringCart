package com.example.SpringCart.repositories;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringCart.schema.Category;



@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{
     

  
}

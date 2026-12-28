package com.example.SpringCart.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.SpringCart.dtos.CreateProductRequestDto;
import com.example.SpringCart.repositories.ProductRepository;
import com.example.SpringCart.schema.Category;
import com.example.SpringCart.schema.Product;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
    

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public Product createProduct(CreateProductRequestDto requestDto){

        Category category = categoryService.getCategoryById(requestDto.getCategoryId());

        Product newProduct = Product.builder()
        .title(requestDto.getTitle())
        .description(requestDto.getDescription())
        .image(requestDto.getImage())
        .price(requestDto.getPrice())
        .category(category)
        .rating(requestDto.getRating())
        .build();

    return productRepository.save(newProduct);  // this will save the product to database ; 
    }

    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }

    public List<Product> getProductsByCategory(String category){
        return productRepository.findByCategory(category);
    }

    public List<String> getAllCategories(){
        return productRepository.findAllCategories();
    }

}

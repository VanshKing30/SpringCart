package com.example.SpringCart.dtos;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.SuperBuilder;


@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class GetProductResponseDto {
    

    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private String image;
    private String rating;

}

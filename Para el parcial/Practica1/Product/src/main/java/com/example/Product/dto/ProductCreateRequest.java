package com.example.Product.dto;

import lombok.Data;

@Data
public class ProductCreateRequest {


    private String nombre;
    private double precio;
    private int  cantidad;
    
}

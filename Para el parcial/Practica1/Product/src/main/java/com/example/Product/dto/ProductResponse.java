package com.example.Product.dto;

import lombok.Data;

@Data
public class ProductResponse {

    private Integer id;
    private String nombre;
    private double precio;
    private int  cantidad;
    
}

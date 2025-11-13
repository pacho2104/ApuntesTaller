package com.example.Product.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.Product.model.ProductModel;

@Repository
public interface IProductRepository extends CrudRepository<ProductModel,Long> {

    
    
}

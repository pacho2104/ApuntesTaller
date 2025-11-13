package com.example.Customer.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.Customer.model.CustomModel;

public interface ICustomRepository extends MongoRepository<CustomModel,String> {

    
    
}

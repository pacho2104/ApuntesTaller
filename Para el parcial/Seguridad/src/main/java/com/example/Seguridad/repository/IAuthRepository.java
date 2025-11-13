package com.example.Seguridad.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.Seguridad.model.AuthModel;

public interface IAuthRepository extends MongoRepository<AuthModel,String>{
    
}

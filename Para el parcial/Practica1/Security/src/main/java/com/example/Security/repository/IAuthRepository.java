package com.example.Security.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.Security.model.AuthModel;

@Repository
public interface IAuthRepository extends CrudRepository<AuthModel,Long>{

    
    
}

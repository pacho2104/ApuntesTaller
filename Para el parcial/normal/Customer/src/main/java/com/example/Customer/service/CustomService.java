package com.example.Customer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Customer.model.CustomModel;
import com.example.Customer.repository.ICustomRepository;

@Service
public class CustomService {

    @Autowired
    ICustomRepository customRepository;

    public List<CustomModel> getAll(){
        return customRepository.findAll();
    }

    public CustomModel getById(String id){
        return customRepository.findById(id).orElse(null);
    }

    public CustomModel create(CustomModel custom){
        return customRepository.save(custom);
    }


    public CustomModel update(String id,CustomModel custom){
        CustomModel existing = customRepository.findById(id).orElse(null);
        if(existing != null){
            existing.setName(custom.getName());
            existing.setLastName(custom.getLastName());
            existing.setAge(custom.getAge());

            return customRepository.save(existing);
        }else{

            return null;
        }
    }

    public void delete(String id){
        customRepository.deleteById(id);
    }


  

   

    
}

package com.example.Customer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Customer.dto.CustomCreateRequest;
import com.example.Customer.dto.CustomRequest;
import com.example.Customer.exception.ResourceNotFoundException;
import com.example.Customer.mapper.CustomMapper;
import com.example.Customer.model.CustomModel;
import com.example.Customer.repository.ICustomRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomService {

    
    private final ICustomRepository customRepository;

    
    private final CustomMapper customMapper;

    public List<CustomModel> getAll(){
        return customRepository.findAll();
    }

    public CustomModel getById(String id){
        return customRepository.findById(id).orElse(null);
    }

    public CustomModel create(CustomCreateRequest custom){  
          
        CustomModel entity = customMapper.createrequest(custom);
        return customRepository.save(entity);
    }

    public CustomModel update(String id,CustomRequest custom){
        CustomModel existing = customRepository.findById(id).orElse(null);
        if(existing == null){

           throw new ResourceNotFoundException("Cliente con ID " + id + " no encontrado"); 
        }
            customMapper.updateRequest(custom, existing);
            return customRepository.save(existing);
          
        
    }

    public void delete(String id){
        customRepository.deleteById(id);
    }


  

   

    
}

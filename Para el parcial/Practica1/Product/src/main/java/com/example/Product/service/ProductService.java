package com.example.Product.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.example.Product.exception.ResourceNotFoundException;
import com.example.Product.dto.ProductCreateRequest;
import com.example.Product.dto.ProductRequest;
import com.example.Product.mapper.ProductMapper;
import com.example.Product.model.ProductModel;
import com.example.Product.repository.IProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {


    private final IProductRepository producRepository;

    
    private final ProductMapper productMapper;

    public List<ProductModel> getAll(){
        return (List<ProductModel>)producRepository.findAll();
    }

    public ProductModel getById(Long id){
        return producRepository.findById(id).orElse(null);
    }

    public ProductModel create(ProductCreateRequest custom){  
          
        ProductModel entity = productMapper.createrequest(custom);
        return producRepository.save(entity);
    }

    public ProductModel update(Long id,ProductRequest custom){
        ProductModel existing = producRepository.findById(id).orElse(null);
        if(existing == null){

           throw new ResourceNotFoundException("Producto con ID " + id + " no encontrado"); 
        }
            productMapper.updateRequest(custom, existing);
            return producRepository.save(existing);
          
        
    }

    public void delete(Long id){
        producRepository.deleteById(id);;;
    }


  

   

    
}

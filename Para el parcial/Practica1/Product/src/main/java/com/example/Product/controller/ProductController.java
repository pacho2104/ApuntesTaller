package com.example.Product.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Product.constans.RoutesConstant;
import com.example.Product.dto.ProductCreateRequest;
import com.example.Product.dto.ProductRequest;
import com.example.Product.dto.ProductResponse;
import com.example.Product.mapper.ProductMapper;
import com.example.Product.model.ProductModel;
import com.example.Product.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(RoutesConstant.API_BASE)
@RequiredArgsConstructor
public class ProductController {


    
    private final ProductService customService;


    private final ProductMapper customMapper;


    @GetMapping(RoutesConstant.PRODUCT_GET_ALL)
    public ResponseEntity<List<ProductResponse>> getAll(){
        List<ProductResponse> list = customService.getAll()
        .stream().map(customMapper::toResponse).toList();
        return ResponseEntity.ok(list);
    }
    


    @GetMapping(RoutesConstant.PRODUCT_GET_ID)
    public ResponseEntity<ProductResponse>getById(@PathVariable Long id){
        ProductModel custom=customService.getById(id);
        return (custom != null)
             ?ResponseEntity.ok(customMapper.toResponse(custom))
             :ResponseEntity.notFound().build();
    }

    @PostMapping(RoutesConstant.PRODUCT_REGISTER)
    public ResponseEntity<ProductResponse> create(@RequestBody ProductCreateRequest custom){
        ProductModel create= customService.create(custom);
        return ResponseEntity.ok(customMapper.toResponse(create));
    }


    @PutMapping(RoutesConstant.PRODUCT_UPDATE)
    public ResponseEntity<ProductResponse>update(@PathVariable Long id,@RequestBody ProductRequest custom){
        ProductModel update=customService.update(id, custom);
        return (update != null)
             ?ResponseEntity.ok(customMapper.toResponse(update))
             :ResponseEntity.notFound().build();
    }

     
    @DeleteMapping(RoutesConstant.PRODUCT_DELETE)
    public ResponseEntity<Void> delete (@PathVariable Long id){
        customService.delete(id);

        return ResponseEntity.noContent().build();
    }



    
}

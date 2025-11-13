package com.example.Product.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.example.Product.dto.ProductCreateRequest;
import com.example.Product.dto.ProductRequest;
import com.example.Product.dto.ProductResponse;
import com.example.Product.model.ProductModel;


@Component
public class ProductMapper {

    private ModelMapper mapper = new ModelMapper();

    public void updateRequest(ProductRequest request, ProductModel entity) {
        mapper.map(request, entity);
    }


    public ProductResponse toResponse(ProductModel entity){
        return mapper.map(entity, ProductResponse.class);
    }
    
    public ProductModel createrequest(ProductCreateRequest request){

        return mapper.map(request,ProductModel.class );
    }
}

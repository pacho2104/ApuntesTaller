package com.example.Customer.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.example.Customer.dto.CustomCreateRequest;
import com.example.Customer.dto.CustomRequest;
import com.example.Customer.dto.CustomResponse;
import com.example.Customer.model.CustomModel;

@Component
public class CustomMapper {

    private ModelMapper mapper = new ModelMapper();

    public void updateRequest(CustomRequest request, CustomModel entity) {
        mapper.map(request, entity);
    }


    public CustomResponse toResponse(CustomModel entity){
        return mapper.map(entity, CustomResponse.class);
    }
    
    public CustomModel createrequest(CustomCreateRequest request){

        return mapper.map(request,CustomModel.class );
    }
}

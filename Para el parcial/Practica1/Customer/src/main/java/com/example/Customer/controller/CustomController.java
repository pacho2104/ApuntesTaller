package com.example.Customer.controller;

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
import com.example.Customer.constans.RoutesConstant;
import com.example.Customer.dto.CustomCreateRequest;
import com.example.Customer.dto.CustomRequest;
import com.example.Customer.dto.CustomResponse;
import com.example.Customer.mapper.CustomMapper;
import com.example.Customer.model.CustomModel;
import com.example.Customer.service.CustomService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(RoutesConstant.API_BASE)
@RequiredArgsConstructor
public class CustomController {


    
    private final CustomService customService;


    private final CustomMapper customMapper;


    @GetMapping(RoutesConstant.CUSTOM_GET_ALL)
    public ResponseEntity<List<CustomResponse>> getAll(){
        List<CustomResponse> list = customService.getAll()
        .stream().map(customMapper::toResponse).toList();
        return ResponseEntity.ok(list);
    }
    


    @GetMapping(RoutesConstant.CUSTOM_GET_ID)
    public ResponseEntity<CustomResponse>getById(@PathVariable String id){
        CustomModel custom=customService.getById(id);
        return (custom != null)
             ?ResponseEntity.ok(customMapper.toResponse(custom))
             :ResponseEntity.notFound().build();
    }

    @PostMapping(RoutesConstant.CUSTOM_REGISTER)
    public ResponseEntity<CustomResponse> create(@RequestBody CustomCreateRequest custom){
        CustomModel create= customService.create(custom);
        return ResponseEntity.ok(customMapper.toResponse(create));
    }


    @PutMapping(RoutesConstant.CUSTOM_UPDATE)
    public ResponseEntity<CustomResponse>update(@PathVariable String id,@RequestBody CustomRequest custom){
        CustomModel update=customService.update(id, custom);
        return (update != null)
             ?ResponseEntity.ok(customMapper.toResponse(update))
             :ResponseEntity.notFound().build();
    }

     
    @DeleteMapping(RoutesConstant.CUSTOM_DELETE)
    public ResponseEntity<Void> delete (@PathVariable String id){
        customService.delete(id);

        return ResponseEntity.noContent().build();
    }



    
}

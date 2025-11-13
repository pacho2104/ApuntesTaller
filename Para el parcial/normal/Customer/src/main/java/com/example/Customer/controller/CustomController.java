package com.example.Customer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Customer.model.CustomModel;
import com.example.Customer.service.CustomService;

@RestController
@RequestMapping("/api/customers")
public class CustomController {


    @Autowired
    private CustomService customService;


    @GetMapping("/get-all")
    public List<CustomModel> getAll(){
        return customService.getAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<CustomModel>getById(@PathVariable String id){
        CustomModel custom=customService.getById(id);
        return (custom != null)
             ?ResponseEntity.ok(custom)
             :ResponseEntity.notFound().build();
    }

    @PostMapping("/register")
    public CustomModel create(@RequestBody CustomModel custom){
        return customService.create(custom);
    }


    @PutMapping("/{id}")
    public ResponseEntity<CustomModel>update(@PathVariable String id,@RequestBody CustomModel custom){
        CustomModel update=customService.update(id, custom);
        return (update != null)
             ?ResponseEntity.ok(update)
             :ResponseEntity.notFound().build();
    }

     
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable String id){
        customService.delete(id);

        return ResponseEntity.noContent().build();
    }



    
}

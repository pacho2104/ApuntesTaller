package com.example.Customer.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection ="customer")
public class CustomModel {


    @Id
    private String id;
    private String name;
    private String lastName;
    private String age;
    

    
}

package com.example.Seguridad.dto;

public class AuthResponse {

    
    private final String userName;

 
    public AuthResponse( String userName) {

        this.userName = userName;
  
    }
 
 
    public String getUserName() {
        return userName;
    }
    
}

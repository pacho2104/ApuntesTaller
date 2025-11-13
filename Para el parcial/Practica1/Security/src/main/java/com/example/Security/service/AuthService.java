package com.example.Security.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Security.model.AuthModel;
import com.example.Security.repository.IAuthRepository;

@Service
public class AuthService {

    @Autowired
    IAuthRepository authRepository;

     public List<AuthModel>  getAcces() {
       
        return (List<AuthModel>) authRepository.findAll();
    }
   
    public Boolean validatedCredentials(String UserName, String Password) {
        List<AuthModel> result = (List<AuthModel>) authRepository.findAll();
        List<AuthModel> resultFilter = result.stream()
                .filter(t -> t.getUsername().equals(UserName) && t.getPassword().equals(Password))
                .collect(Collectors.toList());
        if (null == resultFilter || resultFilter.isEmpty()) {
            return false;
        }
        return true;
    }




    
}

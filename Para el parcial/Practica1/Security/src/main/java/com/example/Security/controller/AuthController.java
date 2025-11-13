package com.example.Security.controller;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Security.dto.AuthRequest;
import com.example.Security.dto.AuthResponse;
import com.example.Security.model.AuthModel;
import com.example.Security.service.AuthService;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

      @Autowired
      AuthService authService;
     Logger logger = LoggerFactory.getLogger(AuthController.class);

    @GetMapping("/get-all")
    public List<AuthModel> get() {
        return authService.getAcces();
    }

    @PostMapping("/login")
    public ResponseEntity<?> post(@RequestBody AuthRequest request) throws Exception {
        logger.info("Post: Username {} - Password {}", request.getUsername(), request.getPassword());

          if (!authService.validatedCredentials(request.getUsername(), request.getPassword())) {
            return new ResponseEntity<String>("INVALID_CREDENTIALS", HttpStatus.UNAUTHORIZED);
        }
    
        AuthResponse response = new AuthResponse(request.getUsername());

        return ResponseEntity.ok(response);
    }




    
}

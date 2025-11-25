package com.auth_service.controller;

import com.auth_service.dto.AuthenticationRequest;
import com.auth_service.dto.RegisterRequest;
import com.auth_service.service.LoginService;
import com.auth_service.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    RegisterService registerService;

    @Autowired
    LoginService loginService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody RegisterRequest registerRequest){
        String token = registerService.registerUser(registerRequest);
        return new ResponseEntity<>(token, HttpStatus.CREATED);
    }


    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody AuthenticationRequest authenticationRequest){
        String token = loginService.loginUser(authenticationRequest);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

}

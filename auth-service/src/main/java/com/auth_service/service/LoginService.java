package com.auth_service.service;

import com.auth_service.dto.AuthenticationRequest;
import com.auth_service.dto.RegisterRequest;
import com.auth_service.dto.UserServiceResponse;
import com.auth_service.exception.UserNotCreatedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LoginService {

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    JwtService jwtService;

    public String loginUser(AuthenticationRequest authenticationRequest){
        ResponseEntity<UserServiceResponse> userServiceResponseEntity = restTemplate.getForEntity("http://USER-SERVICE/user/get?email="+authenticationRequest.getUsername(),UserServiceResponse.class);
        if(userServiceResponseEntity.getStatusCode().is2xxSuccessful()){
            if(authenticationRequest.getPassword().equals(userServiceResponseEntity.getBody().getPassword()))
             return jwtService.generateAccessToken(userServiceResponseEntity.getBody().getEmail(), userServiceResponseEntity.getBody().getRole());
            else
                throw new RuntimeException("Wrong Password, Please try again");
        }
        throw new UserNotCreatedException("User Not Found");
    }

}

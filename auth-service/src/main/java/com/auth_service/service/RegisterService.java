package com.auth_service.service;

import com.auth_service.dto.RegisterRequest;
import com.auth_service.dto.UserServiceResponse;
import com.auth_service.exception.UserNotCreatedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RegisterService {

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    JwtService jwtService;

    //http://localhost:8080/
    public String registerUser(RegisterRequest registerRequest){
         ResponseEntity<UserServiceResponse> userServiceResponseEntity = restTemplate.postForEntity("http://USER-SERVICE/user/register",registerRequest, UserServiceResponse.class);
        if(userServiceResponseEntity.getStatusCode().is2xxSuccessful()){
            return jwtService.generateAccessToken(userServiceResponseEntity.getBody().getEmail(), userServiceResponseEntity.getBody().getRole());
        }
        throw new UserNotCreatedException("User Not Created");
    }
}

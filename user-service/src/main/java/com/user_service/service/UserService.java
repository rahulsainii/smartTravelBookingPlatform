package com.user_service.service;

import com.netflix.discovery.converters.Auto;
import com.user_service.dao.UserRepository;
import com.user_service.dto.RegisterRequest;
import com.user_service.entities.User;
import com.user_service.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserMapper userMapper;

    public User registerUser(RegisterRequest registerRequest){
        User user = userMapper.maptoUser(registerRequest);
        return userRepository.save(user);
    }

    public User getUserById(Long id){
        return userRepository.findById(id).get();
    }

    public User getUserByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public User updateUser(RegisterRequest registerRequest){
        User user = userMapper.maptoUser(registerRequest);
        return userRepository.save(user);
    }

}


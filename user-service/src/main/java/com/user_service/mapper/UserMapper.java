package com.user_service.mapper;

import com.user_service.dto.RegisterRequest;
import com.user_service.entities.User;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User maptoUser(RegisterRequest registerRequest){

        User user = new User();
        if(StringUtils.isNotEmpty(registerRequest.getEmail())){
            user.setEmail(registerRequest.getEmail());
        }
        if(StringUtils.isNotEmpty(registerRequest.getMobile())){
            user.setMobile(registerRequest.getMobile());
        }
        if(StringUtils.isNotEmpty(registerRequest.getPassword())){
            user.setPassword(registerRequest.getPassword());
        }
        if(StringUtils.isNotEmpty(registerRequest.getRole())){
            user.setRole(registerRequest.getRole());
        }
        return user;
    }

}

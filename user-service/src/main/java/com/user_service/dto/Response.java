package com.user_service.dto;

import lombok.Data;

@Data
public class Response {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String role;
}

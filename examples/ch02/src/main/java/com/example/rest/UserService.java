package com.example.rest;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    public UserInfo findInfo(Long userId) { return new UserInfo(userId, "kim"); }
}

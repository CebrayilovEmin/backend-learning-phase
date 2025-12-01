package com.instagram.service;

import com.instagram.dto.UserResponseDto;
import com.instagram.service.impl.UserServiceImpl;

import java.util.List;

public interface UserService {
    List<UserResponseDto> getUserList(String surname);
}

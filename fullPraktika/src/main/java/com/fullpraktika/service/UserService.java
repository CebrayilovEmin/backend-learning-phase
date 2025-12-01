package com.fullpraktika.service;

import com.fullpraktika.dto.UserRequestDto;
import com.fullpraktika.dto.UserResponseDto;

import java.util.List;

public interface UserService {
    void addUser(UserRequestDto dto);
    void addUserList(List<UserRequestDto> dtoList);
    UserResponseDto getUser(Long id);
    List<UserResponseDto> getUserList();
    UserResponseDto getUserName(String name);
}

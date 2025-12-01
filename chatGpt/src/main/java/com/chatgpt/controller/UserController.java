package com.chatgpt.controller;

import com.chatgpt.dao.entity.UserEntity;
import com.chatgpt.dto.UserDto;
import com.chatgpt.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserMapper userMapper;

    @PostMapping("add")

    public UserEntity addUser(UserDto dto){
        return userMapper.dtoToEntity(dto);
    }

}

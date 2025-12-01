package com.instagram.service.impl;

import com.instagram.dao.repository.UserRepository;
import com.instagram.dto.UserResponseDto;
import com.instagram.mapper.UserMapper;
import com.instagram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    @Override
    public List<UserResponseDto> getUserList(String surname) {
        return userMapper.dtoToEntityList(userRepository.getAllUser(surname));
    }
}

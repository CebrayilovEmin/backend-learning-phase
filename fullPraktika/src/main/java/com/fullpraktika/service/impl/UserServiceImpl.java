package com.fullpraktika.service.impl;

import com.fullpraktika.dao.entity.UserEntity;
import com.fullpraktika.dao.repository.UserRepository;
import com.fullpraktika.dto.UserRequestDto;
import com.fullpraktika.dto.UserResponseDto;
import com.fullpraktika.exception.NameNotFoundException;
import com.fullpraktika.mapper.UserMapper;
import com.fullpraktika.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    @Override
    public void addUser(UserRequestDto dto) {
        userRepository.save(userMapper.dtoToEntity(dto));
    }

    @Override
    public void addUserList(List<UserRequestDto> dtoList) {
        userRepository.saveAll(userMapper.dtoToEntityList(dtoList));
    }

    @Override
    public UserResponseDto getUser(Long id) {
       return userMapper.entityToDto(userRepository.findById(id).orElseThrow());

    }

    @Override
    public List<UserResponseDto> getUserList() {
        return userMapper.entityToDtoList(userRepository.findAll());
    }

    @Override
    public UserResponseDto getUserName(String name) {
        UserEntity entity = userRepository.getUser(name).orElseThrow(
                () -> new NameNotFoundException("ad tapilmadi")
        );

        return userMapper.entityToDto(entity);
    }
}

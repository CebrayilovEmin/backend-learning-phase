package com.instagram.mapper;

import com.instagram.dao.entity.UserEntity;
import com.instagram.dto.UserResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {
    public UserResponseDto dtoToEntity(UserEntity e){
        return UserResponseDto.builder()
                .name(e.getName())
                .surname(e.getSurname())
                .age(e.getAge())
                .email(e.getEmail())
                .build();
    }

    public List<UserResponseDto> dtoToEntityList(List<UserEntity> e){
        return e.stream().map(this::dtoToEntity).toList();
    }
}

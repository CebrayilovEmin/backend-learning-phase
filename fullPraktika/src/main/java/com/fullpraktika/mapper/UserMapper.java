package com.fullpraktika.mapper;

import com.fullpraktika.dao.entity.UserEntity;
import com.fullpraktika.dto.UserRequestDto;
import com.fullpraktika.dto.UserResponseDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDto entityToDto(UserEntity entity);
    List<UserResponseDto> entityToDtoList(List<UserEntity> entityList);

    UserEntity dtoToEntity(UserRequestDto dto);
    List<UserEntity> dtoToEntityList(List<UserRequestDto> dtoList);
}

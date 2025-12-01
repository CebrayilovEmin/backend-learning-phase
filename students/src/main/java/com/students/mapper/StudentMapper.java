package com.students.mapper;

import com.students.dao.entity.StudentEntity;
import com.students.dto.StudentRequestDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentMapper {
    public StudentEntity dtoToEntity(StudentRequestDto dto){
    return StudentEntity.builder()
            .name(dto.getName())
            .surname(dto.getSurname())
            .age(dto.getAge())
            .email(dto.getEmail())
            .build();
    }

    public StudentRequestDto entityToDto(StudentEntity e){
        return StudentRequestDto.builder()
                .name(e.getName())
                .surname(e.getSurname())
                .age(e.getAge())
                .email(e.getEmail())
                .build();
    }

    public List<StudentRequestDto> entityToDtoList(List<StudentEntity> e){
        return e.stream().map(this::entityToDto).toList();
    }



}

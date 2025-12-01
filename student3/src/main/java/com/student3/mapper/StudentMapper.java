package com.student3.mapper;

import com.student3.dao.entity.StudentEntity;
import com.student3.dto.StudentRequestDto;
import com.student3.dto.StudentResponseDto;
import jdk.jfr.Name;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentResponseDto entityToDto(StudentEntity e);
    List<StudentResponseDto> entityToDtoList(List<StudentEntity> e);

    @Mapping(source = "fullName",target = "name", qualifiedByName = "nameConvert")
    @Mapping(source = "fullName",target = "surname", qualifiedByName = "surnameConvert")
    StudentEntity dtoToEntity(StudentRequestDto dto);

    @Named("nameConvert")
    default String nameConverters(String fullName){
        return fullName.split(" ")[0];
    }

    @Named("surnameConvert")
    default  String surnameConverters(String fullName){
        return fullName.split(" ")[1];
    }


//    @Mapping(source = "fullName",target = "firstName",qualifiedByName = "nameConverter")
//    @Mapping(source = "fullName",target = "lastName",qualifiedByName = "surnameConverter")
//    UserEntity dtoToEntity(UserDto dto);
//
//    @Mapping(target = "fullName",
//            expression = "java(user.getFirstName() + \" \" + user.getLastName())")
//    UserDto entityToDto(UserEntity entity);
//
//    @Named("firstNameConverter")
//    default String firstNameConverter(String fullName){
//        String[] parts = fullName.split(" ");
//        return parts[0];
//    }
//
//    @Named("lastNameConverter")
//    default String lastNameConverter(String fullName){
//        String[] parts = fullName.split(" ");
//        return parts.length > 1 ? parts[1] :"";
//    }

}

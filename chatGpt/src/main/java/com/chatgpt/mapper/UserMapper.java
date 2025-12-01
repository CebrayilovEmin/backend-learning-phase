package com.chatgpt.mapper;

import com.chatgpt.dao.entity.UserEntity;
import com.chatgpt.dto.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "fullName",target = "firstName",qualifiedByName = "firstNameConverter")
    @Mapping(source = "fullName", target = "lastName", qualifiedByName = "lastNameConverter")
   UserEntity dtoToEntity(UserDto dto);



   @Named("firstNameConverter")
    default String firstNameConverter(String fullName){
       String[] parts = fullName.split(" ");
       return parts[0];
   }

   @Named("lastNameConverter")
   default String lastNameConverter(String fullName){
       String[] parts = fullName.split(" ");
       return parts.length > 1 ? parts[1] : "";
   }

}

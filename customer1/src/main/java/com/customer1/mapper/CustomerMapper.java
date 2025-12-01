package com.customer1.mapper;

import com.customer1.dao.entity.CustomerEntity;
import com.customer1.dto.CustomerRequestDto;
import com.customer1.dto.CustomerResponseDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerResponseDto entityToDto(CustomerEntity entity);
    List<CustomerResponseDto> entityToDtoList(List<CustomerEntity> entities);
    CustomerEntity rDtoToEntity(CustomerRequestDto dto);
}

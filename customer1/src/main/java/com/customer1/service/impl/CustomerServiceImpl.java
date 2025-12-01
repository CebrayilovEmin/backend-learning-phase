package com.customer1.service.impl;

import com.customer1.dao.entity.CustomerEntity;
import com.customer1.dao.repository.CustomerRepository;
import com.customer1.dto.CustomerRequestDto;
import com.customer1.dto.CustomerResponseDto;
import com.customer1.mapper.CustomerMapper;
import com.customer1.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import static javax.print.attribute.standard.MediaSizeName.C;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    @Override
    public void addCustomer(CustomerRequestDto dto) {
    customerRepository.save(customerMapper.rDtoToEntity(dto));
    }

    @Override
    public void deleteCustomer(Long id) {
       CustomerEntity entity = customerRepository.findById(id).orElseThrow();
        customerRepository.delete(entity);

    }

    @Override
    public CustomerResponseDto updateCustomer(Long id, CustomerRequestDto dto) {
        return null;
    }

    @Override
    public CustomerResponseDto getCustomer(Long id) {
        return customerMapper.entityToDto(customerRepository.findById(id).orElseThrow());
    }
}

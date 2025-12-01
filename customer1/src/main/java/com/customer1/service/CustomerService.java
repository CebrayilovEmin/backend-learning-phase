package com.customer1.service;

import com.customer1.dto.CustomerRequestDto;
import com.customer1.dto.CustomerResponseDto;

public interface CustomerService {
    void addCustomer(CustomerRequestDto dto);
    void deleteCustomer(Long id);
    CustomerResponseDto updateCustomer(Long id,CustomerRequestDto dto);
    CustomerResponseDto getCustomer(Long id);
}

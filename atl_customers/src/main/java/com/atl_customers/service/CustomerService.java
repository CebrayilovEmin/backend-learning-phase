package com.atl_customers.service;

import com.atl_customers.dao.entity.CustomerEntity;
import com.atl_customers.dto.CustomerRequestDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CustomerService {
    String addCustomer(CustomerRequestDto dto);
    void deleteCustomer(Long id);
    List<CustomerEntity> getCustomers();
}

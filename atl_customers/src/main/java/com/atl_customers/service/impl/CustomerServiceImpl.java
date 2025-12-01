package com.atl_customers.service.impl;

import com.atl_customers.dao.entity.CustomerEntity;
import com.atl_customers.dao.repository.CustomerRepository;
import com.atl_customers.dto.CustomerRequestDto;
import com.atl_customers.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;


    @Override
    public String addCustomer(CustomerRequestDto dto) {
        CustomerEntity entityTable = new CustomerEntity(dto.getName(),dto.getSurname(),dto.getAge(),dto.getPhoneNumber());
        customerRepository.save(entityTable);
        return "Qeydiyyatiniz ugurla basa catdi";
    }

    @Override
    public void deleteCustomer(Long Id) {
        CustomerEntity user = customerRepository.findById(Id).orElseThrow();
        customerRepository.delete(user);

    }

    @Override
    public List<CustomerEntity> getCustomers() {
        return customerRepository.findAll();
    }
}

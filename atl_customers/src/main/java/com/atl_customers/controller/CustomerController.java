package com.atl_customers.controller;

import com.atl_customers.dao.entity.CustomerEntity;
import com.atl_customers.dto.CustomerRequestDto;
import com.atl_customers.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/")
@RequiredArgsConstructor
public class CustomerController {
    @Qualifier("customerService")
    private final CustomerService service;

    @PostMapping("add")
   public String addCustomer(@RequestBody CustomerRequestDto dto){
       return service.addCustomer(dto);
   }

   @DeleteMapping("/delete/{id}")
   public void deleteCustomer(@PathVariable("id") Long id){
       service.deleteCustomer(id);
   }

    @GetMapping("get")
   public List<CustomerEntity> getCustomers(){
        return service.getCustomers();
   }
}

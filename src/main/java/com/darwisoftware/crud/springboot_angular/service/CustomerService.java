package com.darwisoftware.crud.springboot_angular.service;

import com.darwisoftware.crud.springboot_angular.entity.Customer;

import java.util.List;

public interface CustomerService { // only cite CustomerService methods, interface allows create all necessary services

    Customer save(Customer customer);
    List<Customer> findAll();
    Customer findById(Integer id);
    void deleteById(Integer id);
    Customer update(Customer customer);

}

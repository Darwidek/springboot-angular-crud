package com.darwisoftware.crud.springboot_angular.service;

import com.darwisoftware.crud.springboot_angular.entity.Customer;
import com.darwisoftware.crud.springboot_angular.exception.ResourceNotFoundException;
import com.darwisoftware.crud.springboot_angular.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // define CustomerService methods
public class CustomerServiceImpl implements CustomerService { // implementing service methods using repository

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override // overwrites the service methods
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public Customer findById(Integer id) {

        Customer customer = customerRepository.findById(id).orElseThrow(
                () -> {
                    throw new ResourceNotFoundException("Customer con id" + id + "no se encuentra");
                }
        );
        // return customerRepository.findById(id).get();  returns optional
        return customer;
    }

    @Override
    public void deleteById(Integer id) {
        customerRepository.deleteById(id);
    }

    @Override
    public Customer update(Customer customer) {
        return customerRepository.save(customer); // also save with new or existing id
    }
}

package com.darwisoftware.crud.springboot_angular.controller;

import com.darwisoftware.crud.springboot_angular.entity.Customer;
import com.darwisoftware.crud.springboot_angular.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // manage http request/response in JSON body format
// http://localhost:8080/api/customers as common main root url
@RequestMapping("api/customers") // set main url http://localhost:8080/api/customers
@CrossOrigin(origins="http://localhost:4200") // allow angular access
public class CustomerController {

    private final CustomerService customerService; // const contains methods defined in customerServiceImpl

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // http://localhost:8080/api/customers/save
    @PostMapping("/save") // http post by html form, it sends json customer object
    public Customer save(@RequestBody Customer customer) {
        return customerService.save(customer);
    }

    // http://localhost:8080/api/customers
    @GetMapping
    public List<Customer> findAll() {
        return customerService.findAll();
    }

    // http://localhost:8080/api/customers/{id}
    @GetMapping("/{id}")
    public Customer findById(@PathVariable Integer id) {
        return customerService.findById(id);
    }

    // http://localhost:8080/api/customers/{id}
    @DeleteMapping("/{id}") // only void method when the customer be deleted.---aq21
    public void deleteById(@PathVariable Integer id) {
        customerService.deleteById(id);
    }

    // http://localhost:8080/api/customers/delete
    @PutMapping("/update")
    public Customer updateCustomer(@RequestBody Customer customer){
        Customer customerDb = customerService.findById(customer.getId()); // find editable customer
        customerDb.setFirstName(customer.getFirstName());
        customerDb.setLastName(customer.getLastName());
        customerDb.setEmail(customer.getEmail());
        return customerService.update(customerDb); // remeber this excecutes save()
    }
}

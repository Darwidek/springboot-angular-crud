package com.darwisoftware.crud.springboot_angular.repository;

import com.darwisoftware.crud.springboot_angular.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository <Customer, Integer> { // class to bbdd access (delete,save..)

 }

package com.example.customer_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;


    public Customers createCustomer(Customers customer){
        return this.repository.save(customer);
    }


    public Iterable<Customers> getAllCustomers(){
        return this.repository.findAll();
    }

    public Customers findCustomerById(int id){
        return this.repository.findById(id).orElse(null);
    }

    public void deleteCustomerById(int id){
        this.repository.deleteById(id);
    }
}

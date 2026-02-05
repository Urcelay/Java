package com.example.customers.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.customers.entities.Customer;
import com.example.customers.services.CustomerService;

//Esta clase contiene la lógica de negocio
@Service
public class CustomerController {
    @Autowired
    private CustomerService service;

    public Customer getCustomer(@PathVariable Integer id) {
        return service.getCustomer(id);
    }

    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    public void removeCustomer(@PathVariable Integer id) {
        service.removeCustomer(id);
    }

    public void addCustomer(@RequestBody Customer customer) {
        service.addCustomer(customer);
    }

    public void updateCustomer(@PathVariable Integer id,
                               @RequestBody Customer updateCustomer) {

        service.updateCustomer(id,updateCustomer);
    }

    public List<Customer> searchCustomer(
            @RequestParam(name = "email", required = false) String email,
            @RequestParam(name = "address", required = false) String address) {

        return service.searchCustomer(email,address);
    }
}
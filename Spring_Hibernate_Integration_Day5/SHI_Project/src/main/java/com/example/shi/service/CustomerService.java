package com.example.shi.service;


import com.example.shi.model.Customer;

import java.util.List;

public interface CustomerService {
    void save(Customer c);
    List<Customer> getAllCustomers();
}

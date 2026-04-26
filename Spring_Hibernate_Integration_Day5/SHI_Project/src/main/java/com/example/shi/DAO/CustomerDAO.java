package com.example.shi.DAO;

import com.example.shi.model.Customer;

import java.util.List;

public interface CustomerDAO {
    void save(Customer c);
    List<Customer> getAllCustomers();
}

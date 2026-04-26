package com.example.shi.service;

import com.example.shi.DAO.CustomerDAO;
import com.example.shi.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService{
    @Autowired
    CustomerDAO dao;

    @Override
    public void save(Customer c){
        dao.save(c);
    }

    @Override
    public List<Customer> getAllCustomers(){
        return dao.getAllCustomers();
    }
}

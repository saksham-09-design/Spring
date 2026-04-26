package com.example.shi.DAO;

import com.example.shi.model.Customer;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
public class CustomerDAOImpl implements CustomerDAO{

    @Autowired
    SessionFactory sessionFactory;

    @Override
    @Transactional
    public void save(Customer c){
        Session session = sessionFactory.openSession();
        session.save(c);
        session.close();
    }

    @Override
    @Transactional
    public List<Customer> getAllCustomers(){
        return sessionFactory.getCurrentSession().createQuery("from Customer").list();
    }

}

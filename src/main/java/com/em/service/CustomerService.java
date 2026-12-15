package com.em.service;

import com.em.entity.Customer;

import java.util.List;

public interface CustomerService {
    public Customer saveCustomer(Customer customer);
    public List<Customer> getAllCustomers();
    public Customer getCustomerById(Long id);
    public Customer updateCustomer(Long id, Customer customer);
    public void deleteCustomer(Long id);

}

package com.em.serviceimpl;

import com.em.entity.Customer;
import com.em.exception.ResourceNotFoundException;
import com.em.repository.CustomerRepository;
import com.em.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Customer saveCustomer(Customer customer) {

        log.info("Saving customer");

        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long customerId) {

        return customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id : " + customerId));
    }

    @Override
    public Customer updateCustomer(Long customerId,
                                   Customer customer) {

        Customer dbCustomer = getCustomerById(customerId);

        dbCustomer.setCustomerName(customer.getCustomerName());
        dbCustomer.setEmail(customer.getEmail());
        dbCustomer.setMobile(customer.getMobile());

        return customerRepository.save(dbCustomer);
    }

    @Override
    public void deleteCustomer(Long customerId) {

        Customer customer = getCustomerById(customerId);

        customerRepository.delete(customer);
    }
}
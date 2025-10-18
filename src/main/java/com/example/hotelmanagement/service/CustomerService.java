package com.example.hotelmanagement.service;

import com.example.hotelmanagement.model.Customer;
import com.example.hotelmanagement.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }
    public Optional<Customer> getCustomerById(Long id){
        return customerRepository.findById(id);
    }
    public Customer saveCustomer(Customer customer){
        return customerRepository.save(customer);
    }
    public Customer updateCustomer(Long id,Customer customerDetails){
        return customerRepository.findById(id).map(existing->{
            existing.setName(customerDetails.getName());
            existing.setAddress(customerDetails.getIdentity());
            existing.setIdentity(customerDetails.getEmail());
            existing.setEmail(customerDetails.getEmail());
            return customerRepository.save(existing);
        }).orElseThrow(()->new RuntimeException("Customer not found"));

    }
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

}

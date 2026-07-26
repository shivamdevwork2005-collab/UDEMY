package com.bank.app.service;

import com.bank.app.Repository.CustomerRepository;
import com.bank.app.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    @Autowired
    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer createCustomer(Customer customer){
        return repository.save(customer);
    }

    public List<Customer> getAllCustomer(){
        return repository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id){
        return repository.findById(id);
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        return repository.findById(id)
            .map(existing -> {
                existing.setFirstName(updatedCustomer.getFirstName());
                existing.setLastName(updatedCustomer.getLastName());
                existing.setEmail(updatedCustomer.getEmail());
                existing.setPhoneNumber((updatedCustomer.getPhoneNumber()));

                return repository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Customer Not Found with id " + id));
    }

    public void deleteCustomer(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Customer Not Found with id "+id);
        }
        repository.deleteById(id);
    }

}



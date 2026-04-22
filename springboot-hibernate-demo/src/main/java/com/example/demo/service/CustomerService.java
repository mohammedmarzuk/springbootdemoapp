package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

	@Autowired
	private final CustomerRepository CustomerRepository;
	
	  public Customer getCustomerById(Long id) {
	        return CustomerRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
	    }
}

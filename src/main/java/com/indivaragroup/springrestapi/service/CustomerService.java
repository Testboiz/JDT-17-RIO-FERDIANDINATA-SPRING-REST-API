package com.indivaragroup.springrestapi.service;

import com.indivaragroup.springrestapi.dto.CustomerRequest;
import com.indivaragroup.springrestapi.entity.Customer;
import com.indivaragroup.springrestapi.exception.NotFoundException;
import com.indivaragroup.springrestapi.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Component
public class CustomerService {
  private final CustomerRepository customerRepository;
  public Customer save(CustomerRequest request){
    return customerRepository.save(new Customer(request));
  }

  public List<Customer> findAll(){
    return customerRepository.findAll();
  }

  public Customer findById(UUID id){
    return customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer Not Found"));
  }

  public Customer updateCustomer(UUID id, CustomerRequest customerRequest){
    Customer customer = customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer Not Found"));
    customer.setName(customerRequest.name());
    customer.setEmail(customerRequest.email());
    customer.setAddress(customerRequest.address());
    customer.setPhone(customerRequest.phone());
    return customerRepository.save(customer);
  }

  public void deleteById(UUID id){
    if (!customerRepository.existsById(id)) {
      throw new NotFoundException("Customer Not Found");
    }
    customerRepository.deleteById(id);
  }

}

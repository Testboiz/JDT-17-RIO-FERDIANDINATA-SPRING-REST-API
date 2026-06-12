package com.indivaragroup.springrestapi.controller;

import com.indivaragroup.springrestapi.dto.CustomerRequest;
import com.indivaragroup.springrestapi.entity.Customer;
import com.indivaragroup.springrestapi.exception.NotFoundException;
import com.indivaragroup.springrestapi.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@AllArgsConstructor
public class CustomerController {
  private final CustomerService customerService;

  @PostMapping("/api/customers/register")
  public ResponseEntity<Void> registerCustomer(@RequestBody CustomerRequest customerRequest){
    Customer saved = customerService.save(customerRequest);
    URI location = ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/customers/{id}")
      .buildAndExpand(saved.getId())
      .toUri();
    return ResponseEntity.created(location).build();
  }

  @GetMapping("/api/customers")
  public ResponseEntity<List<Customer>> getCustomers(){
    return ResponseEntity.ok(customerService.findAll());
  }

  @GetMapping("/api/customers/{id}")
  public ResponseEntity<Customer> getCustomerById(@PathVariable UUID id){
    return ResponseEntity.ok(customerService.findById(id));
  }

  @PostMapping("/api/customers/{id}/update")
  public ResponseEntity<Customer> updateCustomer(@PathVariable UUID id, @RequestBody CustomerRequest customerRequest){
    return ResponseEntity.ok(customerService.updateCustomer(id, customerRequest));
  }

  @PostMapping("/api/customers/{id}/delete")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteCustomer(@PathVariable UUID id){
    customerService.deleteById(id);
  }

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<Map<String, String>> handleNotFound(NotFoundException e){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
  }
}

package com.indivaragroup.springrestapi.entity;

import com.indivaragroup.springrestapi.dto.CustomerRequest;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "mst_customers", schema = "jdt-spring-boot")
@Getter
@Setter
@NoArgsConstructor
public class Customer {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", insertable = false, updatable = false)
  private UUID id;
  @Column(name = "name")
  private String name;
  @Column(name = "email")
  private String email;
  @Column(name = "phone")
  private String phone;
  @Column(name = "address")
  private String address;

  public Customer(CustomerRequest request) {
    this.name = request.name();
    this.email = request.email();
    this.phone = request.phone();
    this.address = request.address();
  }
}

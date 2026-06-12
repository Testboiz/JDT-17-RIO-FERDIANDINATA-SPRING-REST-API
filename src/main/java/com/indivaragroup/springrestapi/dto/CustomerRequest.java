package com.indivaragroup.springrestapi.dto;

public record CustomerRequest(
  String name,
  String email,
  String phone,
  String address
) {

}

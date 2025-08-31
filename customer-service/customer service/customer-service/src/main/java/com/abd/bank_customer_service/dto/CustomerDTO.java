package com.abd.bank_customer_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {
    private Long id;
    private String FirstName;
    private String LastName;
    private String Email;
    private String Phone;
    private String  Address;
}
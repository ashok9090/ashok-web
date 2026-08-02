package com.example.webflux.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Document(collection = "employee")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {


     @Id
    private String id;

    private String first_name;
 
    private String last_name;

    private String email;

    private Double salary;

}

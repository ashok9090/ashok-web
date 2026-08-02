package com.example.webflux.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.example.webflux.entity.Employee;

public interface EmployeeRepo extends ReactiveMongoRepository<Employee, String>{

}

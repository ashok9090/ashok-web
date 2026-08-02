package com.example.webflux.service;

import com.example.webflux.dto.EmployeeDto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EmployeeService {

    Mono<EmployeeDto> getAllEmployees(String id);

    Flux<EmployeeDto> getAllEmployeesFlux();
}

package com.example.webflux.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.webflux.dto.EmployeeDto;
import com.example.webflux.service.EmployeeService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;


    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{id}")   
    public Mono<EmployeeDto> getAllEmployees(@PathVariable String id) {
        return employeeService.getAllEmployees(id);
    }

    @GetMapping("/flux")
    public Flux<EmployeeDto> getAllEmployeesFlux() {
        return employeeService.getAllEmployeesFlux();
    }
}

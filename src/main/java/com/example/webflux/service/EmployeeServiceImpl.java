package com.example.webflux.service;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.example.webflux.dto.EmployeeDto;
import com.example.webflux.entity.Employee;
import com.example.webflux.repository.EmployeeRepo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EmployeeServiceImpl implements EmployeeService {

   private final EmployeeRepo employeeRepo;

    public EmployeeServiceImpl(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Override
    public Flux<EmployeeDto> getAllEmployeesFlux() {
      
        return employeeRepo.findAll().map(EmployeeServiceImpl::convertToDto);
    }   

    @Override
    public Mono<EmployeeDto> getAllEmployees(String id) {
       return employeeRepo.findById(id).map(EmployeeServiceImpl::convertToDto);
    }

    public static EmployeeDto convertToDto(Employee employee) {
        EmployeeDto employeeDto = new EmployeeDto();
        BeanUtils.copyProperties(employee, employeeDto);
        return employeeDto;
    }
    
}

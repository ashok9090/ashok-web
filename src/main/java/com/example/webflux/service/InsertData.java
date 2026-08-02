package com.example.webflux.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.webflux.entity.Employee;
import com.example.webflux.repository.EmployeeRepo;

import reactor.core.publisher.Flux;

@Component
public class InsertData implements CommandLineRunner {

    private final EmployeeRepo employeeRepo;

    public InsertData(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Override
    public void run(String... args) throws Exception {
     employeeRepo.deleteAll()
                .thenMany(
                    Flux.just(
                       employeeBuilder("Ashok","Das","Email.com",9000),
                        employeeBuilder("Ashok","Das","Email.com",9000)
                        )).flatMap(employeeRepo::save).subscribe(System.out::println);
                        

    }

    public Employee employeeBuilder(String firstName,String lastname,String email,double salary){
        return Employee.builder().first_name(firstName)
        .last_name(lastname)
        .email(email)
        .salary(salary)
        .build();    
    }


}

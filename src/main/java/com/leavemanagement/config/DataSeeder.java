package com.leavemanagement.config;


import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.leavemanagement.entity.Employee;
import com.leavemanagement.entity.Role;
import com.leavemanagement.repository.EmployeeRepository;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner 
{

    private final EmployeeRepository repository;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception 
    {
        if (!repository.existsByEmail("admin@gmail.com")) 
        {
            repository.save(Employee.builder()
                    .employeeName("Admin")
                    .email("admin@gmail.com")
                    .passwordHash(encoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build());
        }
    }
}

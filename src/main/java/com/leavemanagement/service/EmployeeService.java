package com.leavemanagement.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.leavemanagement.entity.Employee;
import com.leavemanagement.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeService 
{
	private final EmployeeRepository employeeRepository;
	private final PasswordEncoder encoder;

	public Employee registerEmployee(Employee e)
	{
		if (employeeRepository.existsByEmail(e.getEmail())) 
		{
            throw new IllegalArgumentException("Email already registered");
        }
		Employee emp = Employee.builder()
                .employeeName(e.getEmployeeName())
                .email(e.getEmail())
                .passwordHash(encoder.encode(e.getPasswordHash()))
                .role(e.getRole())
                .build();
        return employeeRepository.save(emp);
	}

	public List<Employee> getAllEmployees()
	{
		return employeeRepository.findAll();
	}
	
	public boolean login(String email, String rawPassword) 
	{
        Employee emp = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        return encoder.matches(rawPassword, emp.getPasswordHash());
    }
}





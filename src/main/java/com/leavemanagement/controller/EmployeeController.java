package com.leavemanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.leavemanagement.dto.LoginRequest;
import com.leavemanagement.entity.Employee;
import com.leavemanagement.entity.LeaveRequest;
import com.leavemanagement.entity.LeaveResponse;
import com.leavemanagement.repository.EmployeeRepository;
import com.leavemanagement.service.EmployeeService;
import com.leavemanagement.service.LeaveService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController 
{
	private final EmployeeRepository employeeRepository;
	private final EmployeeService employeeService;
	private final LeaveService leaveService;
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody Employee employee) 
	{
	    Employee saved = employeeService.registerEmployee(employee);
	    return ResponseEntity.ok("Employee registered successfully with ID: " + saved.getId());
	}

	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) 
	{
	    boolean success = employeeService.login(loginRequest.getEmail(), loginRequest.getPassword());
	    if (success) {
	        return ResponseEntity.ok("Login successful!");
	    } else {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
	    }
	}

	@PostMapping("/login/applyLeave")
	public ResponseEntity<LeaveResponse> applyLeave(@RequestParam String email, @RequestBody LeaveRequest req) 
	{
		Employee e = employeeRepository.findByEmail(email)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));
		
		req.setEmployee(e);
		
        LeaveRequest saved = leaveService.applyLeave(e, req);

        LeaveResponse resp = new LeaveResponse(saved);
        
        return ResponseEntity.ok(resp);
	}

	@GetMapping("/leaves")
	public ResponseEntity<List<LeaveRequest>> myLeaves(@RequestParam String email) {
	    Employee e = employeeRepository.findByEmail(email).orElseThrow();
	    return ResponseEntity.ok(leaveService.myLeaves(e.getId()));
	}


}

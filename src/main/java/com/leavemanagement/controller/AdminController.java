package com.leavemanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.leavemanagement.entity.Employee;
import com.leavemanagement.entity.LeaveRequest;
import com.leavemanagement.entity.LeaveResponse;
import com.leavemanagement.entity.LeaveStatus;
import com.leavemanagement.service.EmployeeService;
import com.leavemanagement.service.LeaveService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController 
{
	private final EmployeeService employeeService;
	private final LeaveService leaveService;

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> allEmployees() 
    {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }
    
    @PutMapping("/leaves/{id}/status")
    public ResponseEntity<LeaveResponse> updateStatus(@PathVariable Long id, @RequestParam String status) 
    {
        LeaveRequest updated = leaveService.updateStatus(id, status);
        return ResponseEntity.ok(new LeaveResponse(updated));
    }
    
    @GetMapping("/leaves")
    public ResponseEntity<?> leavesByStatus(@RequestParam(required = false) String status) 
    {
    	try 
    	{
            if (status != null) 
            {
                LeaveStatus enumStatus = LeaveStatus.valueOf(status.toUpperCase());
                return ResponseEntity.ok(leaveService.byStatus(enumStatus));
            }
            return ResponseEntity.ok(leaveService.allLeaves());
        } 
    	catch (IllegalArgumentException e) 
    	{
            return ResponseEntity.badRequest().body("Invalid leave status. Allowed: PENDING, APPROVED, REJECTED");
        }
    }
}

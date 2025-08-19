package com.leavemanagement.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.leavemanagement.entity.Employee;
import com.leavemanagement.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeDetailsService implements UserDetailsService
{
	private final EmployeeRepository employeeRepository;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException 
	{
		Employee emp = employeeRepository.findByEmail(email)
							.orElseThrow(() -> new UsernameNotFoundException("Employee not fond with this email : "+email));
		return User.builder().username(emp.getEmail())
					.password(emp.getPasswordHash())
					.roles(emp.getRole().name())
					.build();
	}
}

package com.leavemanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.leavemanagement.entity.LeaveRequest;
import com.leavemanagement.entity.LeaveStatus;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long>
{
	List<LeaveRequest> findByEmployeeId(Long employeeId);	
	
	List<LeaveRequest> findByStatus(LeaveStatus status);
}

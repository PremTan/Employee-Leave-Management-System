package com.leavemanagement.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.leavemanagement.entity.Employee;
import com.leavemanagement.entity.LeaveRequest;
import com.leavemanagement.entity.LeaveStatus;
import com.leavemanagement.repository.LeaveRequestRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class LeaveService
{
	private final LeaveRequestRepository repo;
	private final MailService mailService;
	
	public LeaveRequest applyLeave(Employee e, LeaveRequest leave) 
	{
	    if (leave.getEndDate().isBefore(leave.getStartDate())) {
	        throw new IllegalArgumentException("End date cannot be before start date");
	    }
	    
	    if (leave.getStartDate().isBefore(LocalDate.now())) {
	        throw new IllegalArgumentException("Start date cannot be in the past");
	    }
	    
	    List<LeaveRequest> existing = repo.findByEmployeeId(e.getId());
	    boolean overlap = existing.stream().anyMatch(lr -> !(leave.getEndDate().isBefore(lr.getStartDate()) || 
	    		leave.getStartDate().isAfter(lr.getEndDate())));
	    if (overlap) {
	        throw new IllegalArgumentException("Overlapping leave request already exists");
	    }

	    LeaveRequest lr = LeaveRequest.builder()
	            .employee(e)
	            .startDate(leave.getStartDate())
	            .endDate(leave.getEndDate())
	            .appliedAt(LocalDate.now())
	            .reason(leave.getReason())
	            .status(LeaveStatus.PENDING)
	            .build();
	    return repo.save(lr);
	}
	
	public List<LeaveRequest> myLeaves(Long employeeId) 
	{
	    return repo.findByEmployeeId(employeeId);
	}
	
	public List<LeaveRequest> byStatus(LeaveStatus status) 
	{
        return repo.findByStatus(status);
    }
	
	public LeaveRequest updateStatus(Long id, String status) 
	{
	    LeaveRequest leave = repo.findById(id).orElseThrow();
	    LeaveStatus enumStatus = LeaveStatus.valueOf(status.toUpperCase());
	    leave.setStatus(enumStatus);
	    LeaveRequest saved = repo.save(leave);

	    String subject = "Leave Request " + saved.getStatus() + " - " + saved.getEmployee().getEmployeeName();

	    String body = "Dear " + saved.getEmployee().getEmployeeName() + ",\n\n"
	            + "Your leave request has been reviewed.\n\n"
	            + "📅 *Leave Period:* " + saved.getStartDate() + " to " + saved.getEndDate() + "\n"
	            + "📝 *Your Leave has been : * " + saved.getStatus() + "\n\n"
	            + "If you have any concerns regarding this decision, please reach out to the HR team.\n\n"
	            + "Best Regards,\n"
	            + "HR Department";

	    mailService.sendMail(saved.getEmployee().getEmail(), subject, body);

	    return saved;
	}


	public List<LeaveRequest> allLeaves() 
	{
	    return repo.findAll();
	}
}

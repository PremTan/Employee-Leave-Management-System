package com.leavemanagement.entity;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveResponse 
{
	private Long id;
	private String employeeName;
	private LocalDate startDate;
	private LocalDate endDate;
	private String status;
	private String reason;

	public LeaveResponse(LeaveRequest leave) 
	{
		this.id = leave.getId();
		this.employeeName = leave.getEmployee().getEmployeeName();
		this.startDate = leave.getStartDate();
		this.endDate = leave.getEndDate();
		this.status = leave.getStatus().name();
		this.reason = leave.getReason();
	}
}

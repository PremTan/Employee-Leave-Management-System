package com.leavemanagement.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveRequestDTO 
{
	private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate appliedAt;
    private String reason;
    private String status;
    private String employeeEmail;
}

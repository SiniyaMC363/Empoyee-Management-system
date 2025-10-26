package com.employee.management.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class DepartmentDTO {
    private Long id;
    private String name;
    private LocalDateTime creationDate;
    private Long departmentHeadId;
    private String departmentHeadName;
    private List<EmployeeDTO> employees;
	public Object getName() {
		// TODO Auto-generated method stub
		return null;
	}
	public Object getDepartmentHeadId() {
		// TODO Auto-generated method stub
		return null;
	}
}
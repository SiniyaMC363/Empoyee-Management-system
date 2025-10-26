package com.employee.management.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmployeeDTO {
    private Long id;
    private String name;
    private LocalDate dateOfBirth;
    private BigDecimal salary;
    private Long departmentId;
    private String departmentName;
    private String address;
    private String role;
    private LocalDate joiningDate;
    private BigDecimal yearlyBonusPercentage;
    private Long reportingManagerId;
    private String reportingManagerName;
}
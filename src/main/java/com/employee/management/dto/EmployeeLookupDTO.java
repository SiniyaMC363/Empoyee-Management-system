package com.employee.management.dto;

import lombok.Data;

@Data
public class EmployeeLookupDTO {
    private Long id;
    private String name;
    
    public EmployeeLookupDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
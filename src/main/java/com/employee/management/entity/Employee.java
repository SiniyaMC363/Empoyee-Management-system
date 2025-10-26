package com.employee.management.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    
    private BigDecimal salary;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
    
    private String address;
    
    private String role;
    
    @Column(name = "joining_date")
    private LocalDate joiningDate;
    
    @Column(name = "yearly_bonus_percentage")
    private BigDecimal yearlyBonusPercentage;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporting_manager_id")
    private Employee reportingManager;
}
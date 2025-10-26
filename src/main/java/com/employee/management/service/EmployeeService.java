package com.employee.management.service;

import com.employee.management.dto.EmployeeDTO;
import com.employee.management.dto.EmployeeLookupDTO;
import com.employee.management.entity.Department;
import com.employee.management.entity.Employee;
import com.employee.management.repository.DepartmentRepository;
import com.employee.management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = convertToEntity(employeeDTO);
        Employee savedEmployee = employeeRepository.save(employee);
        return convertToDTO(savedEmployee);
    }

    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        
        updateEmployeeFromDTO(existingEmployee, employeeDTO);
        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        return convertToDTO(updatedEmployee);
    }

    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

    public Page<EmployeeDTO> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable).map(this::convertToDTO);
    }

    public EmployeeDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return convertToDTO(employee);
    }

    public EmployeeDTO updateEmployeeDepartment(Long employeeId, Long newDepartmentId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));
        
        Department newDepartment = departmentRepository.findById(newDepartmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + newDepartmentId));
        
        employee.setDepartment(newDepartment);
        Employee updatedEmployee = employeeRepository.save(employee);
        return convertToDTO(updatedEmployee);
    }

    public Page<EmployeeLookupDTO> getEmployeeLookup(Pageable pageable) {
        return employeeRepository.findAllEmployeeLookup(pageable)
                .map(result -> new EmployeeLookupDTO((Long) result[0], (String) result[1]));
    }

    private Employee convertToEntity(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setDateOfBirth(dto.getDateOfBirth());
        employee.setSalary(dto.getSalary());
        employee.setAddress(dto.getAddress());
        employee.setRole(dto.getRole());
        employee.setJoiningDate(dto.getJoiningDate());
        employee.setYearlyBonusPercentage(dto.getYearlyBonusPercentage());

        if (dto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found with id: " + dto.getDepartmentId()));
            employee.setDepartment(department);
        }

        if (dto.getReportingManagerId() != null) {
            Employee reportingManager = employeeRepository.findById(dto.getReportingManagerId())
                    .orElseThrow(() -> new RuntimeException("Reporting manager not found with id: " + dto.getReportingManagerId()));
            employee.setReportingManager(reportingManager);
        }

        return employee;
    }

    private void updateEmployeeFromDTO(Employee employee, EmployeeDTO dto) {
        if (dto.getName() != null) employee.setName(dto.getName());
        if (dto.getDateOfBirth() != null) employee.setDateOfBirth(dto.getDateOfBirth());
        if (dto.getSalary() != null) employee.setSalary(dto.getSalary());
        if (dto.getAddress() != null) employee.setAddress(dto.getAddress());
        if (dto.getRole() != null) employee.setRole(dto.getRole());
        if (dto.getJoiningDate() != null) employee.setJoiningDate(dto.getJoiningDate());
        if (dto.getYearlyBonusPercentage() != null) employee.setYearlyBonusPercentage(dto.getYearlyBonusPercentage());

        if (dto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found with id: " + dto.getDepartmentId()));
            employee.setDepartment(department);
        }

        if (dto.getReportingManagerId() != null) {
            Employee reportingManager = employeeRepository.findById(dto.getReportingManagerId())
                    .orElseThrow(() -> new RuntimeException("Reporting manager not found with id: " + dto.getReportingManagerId()));
            employee.setReportingManager(reportingManager);
        }
    }

    private EmployeeDTO convertToDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setDateOfBirth(employee.getDateOfBirth());
        dto.setSalary(employee.getSalary());
        dto.setAddress(employee.getAddress());
        dto.setRole(employee.getRole());
        dto.setJoiningDate(employee.getJoiningDate());
        dto.setYearlyBonusPercentage(employee.getYearlyBonusPercentage());

        if (employee.getDepartment() != null) {
            dto.setDepartmentId(employee.getDepartment().getId());
            dto.setDepartmentName(employee.getDepartment().getName());
        }

        if (employee.getReportingManager() != null) {
            dto.setReportingManagerId(employee.getReportingManager().getId());
            dto.setReportingManagerName(employee.getReportingManager().getName());
        }

        return dto;
    }
}
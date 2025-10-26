package com.employee.management.service;

import com.employee.management.dto.DepartmentDTO;
import com.employee.management.dto.EmployeeDTO;
import com.employee.management.entity.Department;
import com.employee.management.entity.Employee;
import com.employee.management.repository.DepartmentRepository;
import com.employee.management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeService employeeService;

    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        Department department = convertToEntity(departmentDTO);
        department.setCreationDate(LocalDateTime.now());
        Department savedDepartment = departmentRepository.save(department);
        return convertToDTO(savedDepartment, false);
    }

    public DepartmentDTO updateDepartment(Long id, DepartmentDTO departmentDTO) {
        Department existingDepartment = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        
        updateDepartmentFromDTO(existingDepartment, departmentDTO);
        Department updatedDepartment = departmentRepository.save(existingDepartment);
        return convertToDTO(updatedDepartment, false);
    }

    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        
        long employeeCount = departmentRepository.countEmployeesInDepartment(id);
        if (employeeCount > 0) {
            throw new RuntimeException("Cannot delete department with assigned employees. Please reassign or remove employees first.");
        }
        
        departmentRepository.delete(department);
    }

    public Page<DepartmentDTO> getAllDepartments(Pageable pageable) {
        return departmentRepository.findAll(pageable).map(dept -> convertToDTO(dept, false));
    }

    public DepartmentDTO getDepartmentById(Long id, boolean expandEmployees) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        return convertToDTO(department, expandEmployees);
    }

    public DepartmentDTO getDepartmentWithEmployees(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        return convertToDTO(department, true);
    }

    private Department convertToEntity(DepartmentDTO dto) {
        Department department = new Department();
        department.setName(dto.getName());

        if (dto.getDepartmentHeadId() != null) {
            Employee departmentHead = employeeRepository.findById(dto.getDepartmentHeadId())
                    .orElseThrow(() -> new RuntimeException("Department head not found with id: " + dto.getDepartmentHeadId()));
            department.setDepartmentHead(departmentHead);
        }

        return department;
    }

    private void updateDepartmentFromDTO(Department department, DepartmentDTO dto) {
        if (dto.getName() != null) {
            department.setName(dto.getName());
        }

        if (dto.getDepartmentHeadId() != null) {
            Employee departmentHead = employeeRepository.findById(dto.getDepartmentHeadId())
                    .orElseThrow(() -> new RuntimeException("Department head not found with id: " + dto.getDepartmentHeadId()));
            department.setDepartmentHead(departmentHead);
        }
    }

    private DepartmentDTO convertToDTO(Department department, boolean expandEmployees) {
        DepartmentDTO dto = new DepartmentDTO();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setCreationDate(department.getCreationDate());

        if (department.getDepartmentHead() != null) {
            dto.setDepartmentHeadId(department.getDepartmentHead().getId());
            dto.setDepartmentHeadName(department.getDepartmentHead().getName());
        }

        if (expandEmployees && department.getEmployees() != null) {
            List<EmployeeDTO> employeeDTOs = department.getEmployees().stream()
                    .map(employeeService::convertToDTO)
                    .collect(Collectors.toList());
            dto.setEmployees(employeeDTOs);
        }

        return dto;
    }
}
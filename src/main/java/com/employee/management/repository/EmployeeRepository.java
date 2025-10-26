package com.employee.management.repository;

import com.employee.management.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Page<Employee> findAll(Pageable pageable);
    
    List<Employee> findByDepartmentId(Long departmentId);
    
    @Query("SELECT e FROM Employee e WHERE e.department.id = :departmentId")
    List<Employee> findEmployeesByDepartmentId(Long departmentId);
    
    @Query("SELECT e.id, e.name FROM Employee e")
    Page<Object[]> findAllEmployeeLookup(Pageable pageable);
    
    @Query("SELECT e FROM Employee e WHERE e.reportingManager IS NULL")
    List<Employee> findEmployeesWithoutManager();
}
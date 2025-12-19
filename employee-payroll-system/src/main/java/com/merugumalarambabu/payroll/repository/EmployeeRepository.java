package com.merugumalarambabu.payroll.repository;

import com.merugumalarambabu.payroll.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

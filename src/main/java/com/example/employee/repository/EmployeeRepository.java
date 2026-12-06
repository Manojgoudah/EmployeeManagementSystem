package com.example.employee.repository;
import com.example.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;
public interface EmployeeRepository extends JpaRepository<Employee,Long>{
 List<Employee> findByEmpNameStartingWithIgnoreCase(String letter);
 List<Employee> findByDojBefore(LocalDate cutoffDate);
 List<Employee> findByBsalaryGreaterThanEqual(BigDecimal salary);
}
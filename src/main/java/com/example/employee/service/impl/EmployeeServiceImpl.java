package com.example.employee.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        employee.setEmpNo(null);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Integer empNo) {
        return employeeRepository.findById(empNo)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + empNo));
    }

    @Override
    public Employee updateEmployee(Integer empNo, Employee employee) {
        Employee existing = getEmployeeById(empNo);
        existing.setEmpName(employee.getEmpName());
        existing.setDoj(employee.getDoj());
        existing.setGender(employee.getGender());
        existing.setBsalary(employee.getBsalary());
        return employeeRepository.save(existing);
    }

    @Override
    public void deleteEmployee(Integer empNo) {
        Employee existing = getEmployeeById(empNo);
        employeeRepository.delete(existing);
    }

    @Override
    public List<Employee> findByNamePrefix(String letter) {
        return employeeRepository.findByEmpNameStartingWithIgnoreCase(letter);
    }

    @Override
    public List<Employee> findWithMinimumExperience(int years) {
        LocalDate cutoffDate = LocalDate.now().minusYears(years);
        return employeeRepository.findByDojBefore(cutoffDate);
    }

    @Override
    public List<Employee> findByMinimumSalary(BigDecimal minSalary) {
        return employeeRepository.findByBsalaryGreaterThanEqual(minSalary);
    }
}

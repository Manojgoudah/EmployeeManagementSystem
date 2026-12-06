package com.example.employee;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class EmployeeManagementApplicationTests {

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void cleanDatabase() {
        employeeRepository.deleteAll();
    }

    @Test
    void contextLoadsAndFlywayCreatesEmployeeTable() {
        assertThat(employeeRepository.count()).isZero();
    }

    @Test
    void employeeCanBePersistedAndReadBack() {
        Employee employee = new Employee(
                "Priya Sharma",
                LocalDate.of(2024, 2, 10),
                "Female",
                new BigDecimal("35000.00")
        );

        Employee saved = employeeRepository.saveAndFlush(employee);
        Employee loaded = employeeRepository.findById(saved.getEmpno()).orElseThrow();

        assertThat(loaded.getEmpName()).isEqualTo("Priya Sharma");
        assertThat(loaded.getBsalary()).isEqualByComparingTo("35000.00");
    }
}

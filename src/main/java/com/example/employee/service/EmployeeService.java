package com.example.employee.service;
import com.example.employee.dto.EmployeeDTO;
import java.math.BigDecimal; import java.util.List;
public interface EmployeeService {
 EmployeeDTO create(EmployeeDTO dto); List<EmployeeDTO> getAll(); EmployeeDTO getById(Long id);
 EmployeeDTO update(Long id,EmployeeDTO dto); void delete(Long id);
 List<EmployeeDTO> byPrefix(String letter); List<EmployeeDTO> byExperience(int years); List<EmployeeDTO> bySalary(BigDecimal minSalary);
}
package com.example.employee.service;
import com.example.employee.dto.EmployeeDTO; import com.example.employee.entity.Employee; import com.example.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal; import java.time.LocalDate; import java.util.List;
@Service @Transactional
public class EmployeeServiceImpl implements EmployeeService{
 private final EmployeeRepository repo;
 public EmployeeServiceImpl(EmployeeRepository repo){this.repo=repo;}
 private Employee toEntity(EmployeeDTO d){return new Employee(d.getEmpName(),d.getDoj(),d.getGender(),d.getBsalary());}
 private EmployeeDTO toDTO(Employee e){return new EmployeeDTO(e.getEmpno(),e.getEmpName(),e.getDoj(),e.getGender(),e.getBsalary());}
 public EmployeeDTO create(EmployeeDTO d){return toDTO(repo.save(toEntity(d)));}
 @Transactional(readOnly=true) public List<EmployeeDTO> getAll(){return repo.findAll().stream().map(this::toDTO).toList();}
 @Transactional(readOnly=true) public EmployeeDTO getById(Long id){return toDTO(repo.findById(id).orElseThrow(()->new RuntimeException("Employee not found: "+id)));}
 public EmployeeDTO update(Long id,EmployeeDTO d){Employee e=repo.findById(id).orElseThrow(()->new RuntimeException("Employee not found: "+id));e.setEmpName(d.getEmpName());e.setDoj(d.getDoj());e.setGender(d.getGender());e.setBsalary(d.getBsalary());return toDTO(repo.save(e));}
 public void delete(Long id){if(!repo.existsById(id))throw new RuntimeException("Employee not found: "+id);repo.deleteById(id);}
 @Transactional(readOnly=true) public List<EmployeeDTO> byPrefix(String letter){return repo.findByEmpNameStartingWithIgnoreCase(letter).stream().map(this::toDTO).toList();}
 @Transactional(readOnly=true) public List<EmployeeDTO> byExperience(int years){if(years<0)throw new IllegalArgumentException("Years must be zero or more");LocalDate cutoff=LocalDate.now().minusYears(years);return repo.findByDojBefore(cutoff).stream().map(this::toDTO).toList();}
 @Transactional(readOnly=true) public List<EmployeeDTO> bySalary(BigDecimal salary){return repo.findByBsalaryGreaterThanEqual(salary).stream().map(this::toDTO).toList();}
}
package com.example.employee.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public class EmployeeDTO {
 private Long empno;
 @NotBlank @Size(max=100) private String empName;
 @NotNull @PastOrPresent private LocalDate doj;
 @NotBlank private String gender;
 @NotNull @DecimalMin("0.01") @Digits(integer=8,fraction=2) private BigDecimal bsalary;
 public EmployeeDTO(){}
 public EmployeeDTO(Long empno,String empName,LocalDate doj,String gender,BigDecimal bsalary){this.empno=empno;this.empName=empName;this.doj=doj;this.gender=gender;this.bsalary=bsalary;}
 public Long getEmpno(){return empno;} public void setEmpno(Long empno){this.empno=empno;}
 public String getEmpName(){return empName;} public void setEmpName(String empName){this.empName=empName;}
 public LocalDate getDoj(){return doj;} public void setDoj(LocalDate doj){this.doj=doj;}
 public String getGender(){return gender;} public void setGender(String gender){this.gender=gender;}
 public BigDecimal getBsalary(){return bsalary;} public void setBsalary(BigDecimal bsalary){this.bsalary=bsalary;}
}
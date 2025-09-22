package com.test.departmentemployeerelationship.DTO;

import java.util.List;

import com.test.departmentemployeerelationship.Entity.Department;
import com.test.departmentemployeerelationship.Entity.Employee;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentAndEmployeeDTO {

    private Department department;

    private List<Employee> employee;
}

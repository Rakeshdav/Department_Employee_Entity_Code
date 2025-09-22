package com.test.departmentemployeerelationship.Service;

import java.util.ArrayList;
import java.util.List;

import org.apache.el.stream.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.test.departmentemployeerelationship.DTO.DepartmentAndEmployeeDTO;
import com.test.departmentemployeerelationship.Entity.Department;
import com.test.departmentemployeerelationship.Entity.Employee;
import com.test.departmentemployeerelationship.Repository.DepartmentRepository;
import com.test.departmentemployeerelationship.Repository.EmployeeRepository;

@Service
public class DepartmentService {

    @Value("${save.department.employee.details}")
    private String responseString;

    @Autowired
    private DepartmentRepository dpr;

    //@Autowired
    //private EmployeeRepository er;

    public ResponseEntity<String> savedepartmentandemployee(DepartmentAndEmployeeDTO dto)
    {

        Department department = new Department();  
        department = dto.getDepartment();

        List<Employee> employee = new ArrayList<>();
        employee = dto.getEmployee();

        department.setEmployees(employee);

        for(Employee e : employee)
        {
            e.setDepartment(department);
        }

        //saving the repo
        dpr.save(department);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseString);
        
    }

    public ResponseEntity<Department> getdetails(Long emp_id) throws RuntimeException
    {
        java.util.Optional<Department> dep = dpr.findById(emp_id);

        try
        {
            if(dep.isPresent())
            {
                return ResponseEntity.status(HttpStatus.FOUND).body(dep.get());
            }
            else
            {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
        }

        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }

    }

}

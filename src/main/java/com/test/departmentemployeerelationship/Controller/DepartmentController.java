package com.test.departmentemployeerelationship.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.departmentemployeerelationship.DTO.DepartmentAndEmployeeDTO;
import com.test.departmentemployeerelationship.Entity.Department;
import com.test.departmentemployeerelationship.Service.DepartmentService;

@RestController
public class DepartmentController {

    @Autowired
    private DepartmentService ds;


    @PostMapping("/saveDetails")
    public ResponseEntity<String> savedepartmentandemployees(@RequestBody DepartmentAndEmployeeDTO dto)
    {   
        return ds.savedepartmentandemployee(dto);

    }

    @GetMapping("/{emp_id}")
    public ResponseEntity<Department> getdetailss(@PathVariable Long emp_id)
    {
        return ds.getdetails(emp_id);

    }

}

package com.test.departmentemployeerelationship.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.test.departmentemployeerelationship.Entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

}

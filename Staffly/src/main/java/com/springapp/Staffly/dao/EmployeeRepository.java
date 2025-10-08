package com.springapp.Staffly.dao;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springapp.Staffly.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
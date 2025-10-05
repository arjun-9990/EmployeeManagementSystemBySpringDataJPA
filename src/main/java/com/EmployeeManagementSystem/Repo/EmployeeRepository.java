package com.EmployeeManagementSystem.Repo;

import org.springframework.data.repository.CrudRepository;

import com.EmployeeManagementSystem.Entity.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

}

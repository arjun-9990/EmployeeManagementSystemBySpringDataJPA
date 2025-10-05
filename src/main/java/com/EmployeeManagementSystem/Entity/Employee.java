package com.EmployeeManagementSystem.Entity;

import java.util.Comparator;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee implements Comparable<Employee> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String name;

	private String email;

	private Long phoneNumber;

	private String designation;

	private Integer salary;

	public Employee() {
		super();
	}

	public Employee(String name, String email, Long phoneNumber, String designation, Integer salary) {
		super();
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.designation = designation;
		this.salary = salary;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(Long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public Integer getSalary() {
		return salary;
	}

	public void setSalary(Integer salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber
				+ ", designation=" + designation + ", salary=" + salary + "]";
	}


	@Override
	public int compareTo(Employee that) {
	    if (this.salary > that.salary) {
	        return 1;
	    } else if (this.salary < that.salary) {
	        return -1;
	    } else {
	        return 0;
	    }
	}


}

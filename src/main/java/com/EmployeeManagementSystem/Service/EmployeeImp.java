package com.EmployeeManagementSystem.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.EmployeeManagementSystem.Entity.Employee;
import com.EmployeeManagementSystem.Repo.EmployeeRepository;

@Service
public class EmployeeImp implements IEmployee {

	private EmployeeRepository employeeRepository;

	@Autowired
	private Scanner sc;

	@Autowired
	public void setEmployeeRepository(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public void addEmployee() {
		System.out.println("Enter Employee Name :- ");
		String name = sc.next();

		System.out.println("Enter Employee Email :- ");
		String email = sc.next();

		System.out.println("Enter Employee PhoneNumber :- ");
		Long phoneNumber = sc.nextLong();

		System.out.println("Enter Employee Designation :- ");
		String designation = sc.next();

		System.out.println("Enter Employee Salary :- ");
		Integer salary = sc.nextInt();

		employeeRepository.save(new Employee(name, email, phoneNumber, designation, salary));
	}

	@Override
	public void addMultipleEmployee() {

		List<Employee> employees = new ArrayList<>();

		System.out.println("How many Employee Record are you want to Insert ");
		Integer no = sc.nextInt();

		for (int i = 1; i <= no; i++) {

			System.out.println("Enter Employee Name :- ");
			String name = sc.next();

			System.out.println("Enter Employee Email :- ");
			String email = sc.next();

			System.out.println("Enter Employee PhoneNumber :- ");
			Long phoneNumber = sc.nextLong();

			System.out.println("Enter Employee Designation :- ");
			String designation = sc.next();

			System.out.println("Enter Employee Salary :- ");
			Integer salary = sc.nextInt();

			employees.add(new Employee(name, email, phoneNumber, designation, salary));
		}

		employeeRepository.saveAll(employees);

	}

	@Override
	public void displayAllEmployee() {
		employeeRepository.findAll().forEach(n -> System.out.println(n));
	}

	@Override
	public void deleteEmployee() {
		System.out.println("Enter id for delete Employee");
		int id = sc.nextInt();
		employeeRepository.deleteById(id);
	}

	@Override
	public void updateEmployee() {

		System.out.println("Enter Id for update Employee");
		int id = sc.nextInt();

		if (employeeRepository.findById(id).isEmpty()) {
			System.out.println("Employee is not their with this ID");
		} else {

			System.out.println("Enter Employee Name to update :- ");
			String name = sc.next();

			System.out.println("Enter Employee Email to update :- ");
			String email = sc.next();

			System.out.println("Enter Employee PhoneNumber to update :- ");
			Long phoneNumber = sc.nextLong();

			System.out.println("Enter Employee Designation to update  :- ");
			String designation = sc.next();

			System.out.println("Enter Employee Salary to update  :- ");
			Integer salary = sc.nextInt();

			employeeRepository.save(new Employee(name, email, phoneNumber, designation, salary));
		}

	}

	@Override
	public void sortEmployee() {

		List<Employee> employees = (List<Employee>) employeeRepository.findAll();

		Collections.sort(employees);

		Iterator<Employee> iterator = employees.iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}

}

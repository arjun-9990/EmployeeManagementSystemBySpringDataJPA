package com.EmployeeManagementSystem;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.EmployeeManagementSystem.Service.EmployeeImp;

@Component
public class EmployeeRunner implements CommandLineRunner {

	@Autowired
	private EmployeeImp employeeImp;

	@Autowired
	private Scanner sc;

	@Override
	public void run(String... args) throws Exception {

		Boolean isExist = true;

		while (isExist) {
			System.out.println("Enter 1 for add Employee");
			System.out.println("Enter 2 for AddMultiple Employee");
			System.out.println("Enter 3 for Display All Employee");
			System.out.println("Enter 4 For Delete Employee");
			System.out.println("Enter 5 for Update Employee");
			System.out.println("Enter 6 for Sort Employee");
			System.out.println("Enter 7 for Exist");

			int key = sc.nextInt();
			switch (key) {
			case 1:
				employeeImp.addEmployee();
				break;
			case 2:
				employeeImp.addMultipleEmployee();
				break;

			case 3:
				employeeImp.displayAllEmployee();
				break;

			case 4:
				employeeImp.deleteEmployee();
				break;

			case 5:
				employeeImp.updateEmployee();
				break;
			case 6:
				employeeImp.sortEmployee();
				break;
			case 7:
				isExist = false;
				break;
			default:
				System.out.println("Wrong no");
			}

		}

	}

}

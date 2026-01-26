package com.payroll.main;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;

import java.util.Scanner;

public class PayrollMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n--- Employee Payroll System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Designation: ");
                    String desig = sc.nextLine();

                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();

                    dao.addEmployee(new Employee(name, dept, desig, salary));
                    break;

                case 2:
                    dao.viewEmployees();
                    break;

                case 3:
                    System.out.print("Employee ID: ");
                    int id = sc.nextInt();
                    dao.deleteEmployee(id);
                    break;

                case 4:
                    System.out.println("👋 Bye");
                    System.exit(0);
            }
        }
    }
}

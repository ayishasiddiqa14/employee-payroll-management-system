package com.payroll.model;

public class Employee {

    private int empId;
    private String name;
    private String department;
    private String designation;
    private double salary;

    public Employee() {}

    public Employee(String name, String department, String designation, double salary) {
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }
    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public String getDesignation() {
        return designation;
    }
    public double getSalary() {
        return salary;
    }
}
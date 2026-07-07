package com.company.ems.service;
import com.company.ems.dao.DepartmentDAO;
import com.company.ems.dao.EmployeeDAO;
import com.company.ems.model.Employee;

import java.util.List;

public class EmployeeService {

    EmployeeDAO employeeDAO = new EmployeeDAO();

    // Add Employee
//    public void addEmployee(Employee employee) {
//        employeeDAO.addEmployee(employee);
//    }

    public void addEmployee(Employee employee) {

        // Employee Name Validation
        if (employee.getEmployeeName() == null || employee.getEmployeeName().trim().isEmpty()) {
            System.out.println("Employee Name cannot be empty.");
            return;
        }

        // Salary Validation
        if (employee.getSalary() <= 10000) {
            System.out.println("Salary must be greater than 10000.");
            return;
        }

        // Email Validation
        if (employee.getEmail() == null ||
                !employee.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            System.out.println("Invalid Email Format.");
            return;
        }

        // Department Validation
        DepartmentDAO departmentDAO = new DepartmentDAO();

        if (departmentDAO.getDepartmentById(employee.getDepartmentId()) == null) {
            System.out.println("Department does not exist.");
            return;
        }

        employeeDAO.addEmployee(employee);
    }
    // View All Employees
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    // Search Employee By ID
    public Employee getEmployeeById(int employeeId) {
        return employeeDAO.getEmployeeById(employeeId);
    }

    // Update Employee
    public void updateEmployee(Employee employee) {
        employeeDAO.updateEmployee(employee);
    }

    // Delete Employee
    public void deleteEmployee(int employeeId) {
        employeeDAO.deleteEmployee(employeeId);
    }
    public Employee getEmployeeByName(String employeeName) {
        return employeeDAO.getEmployeeByName(employeeName);
    }
    // Employee-Department Join
    public void getEmployeeDepartmentDetails() {
        employeeDAO.getEmployeeDepartmentDetails();
    }
}
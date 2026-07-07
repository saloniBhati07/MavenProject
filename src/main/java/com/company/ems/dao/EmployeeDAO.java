package com.company.ems.dao;

import com.company.ems.model.Employee;
import com.company.ems.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // Add Employee
    public void addEmployee(Employee employee) {

        String sql = "INSERT INTO employees(employee_name, email, salary, department_id, designation) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnectionUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, employee.getEmployeeName());
            statement.setString(2, employee.getEmail());
            statement.setDouble(3, employee.getSalary());
            statement.setInt(4, employee.getDepartmentId());
            statement.setString(5, employee.getDesignation());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Added Successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View All Employees
    public List<Employee> getAllEmployees() {

        List<Employee> employeeList = new ArrayList<>();

        String sql = "SELECT * FROM employees";

        try (Connection connection = DBConnectionUtil.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {

                Employee employee = new Employee();

                employee.setEmployeeId(resultSet.getInt("employee_id"));
                employee.setEmployeeName(resultSet.getString("employee_name"));
                employee.setEmail(resultSet.getString("email"));
                employee.setSalary(resultSet.getDouble("salary"));
                employee.setDepartmentId(resultSet.getInt("department_id"));
                employee.setDesignation(resultSet.getString("designation"));

                employeeList.add(employee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employeeList;
    }

    // Search Employee By ID
    public Employee getEmployeeById(int employeeId) {

        String sql = "SELECT * FROM employees WHERE employee_id=?";

        try (Connection connection = DBConnectionUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                Employee employee = new Employee();

                employee.setEmployeeId(resultSet.getInt("employee_id"));
                employee.setEmployeeName(resultSet.getString("employee_name"));
                employee.setEmail(resultSet.getString("email"));
                employee.setSalary(resultSet.getDouble("salary"));
                employee.setDepartmentId(resultSet.getInt("department_id"));
                employee.setDesignation(resultSet.getString("designation"));

                return employee;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update Employee
    public void updateEmployee(Employee employee) {

        String sql = "UPDATE employees SET employee_name=?, email=?, salary=?, department_id=?, designation=? WHERE employee_id=?";

        try (Connection connection = DBConnectionUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, employee.getEmployeeName());
            statement.setString(2, employee.getEmail());
            statement.setDouble(3, employee.getSalary());
            statement.setInt(4, employee.getDepartmentId());
            statement.setString(5, employee.getDesignation());
            statement.setInt(6, employee.getEmployeeId());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Updated Successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Employee
    public void deleteEmployee(int employeeId) {

        String sql = "DELETE FROM employees WHERE employee_id=?";

        try (Connection connection = DBConnectionUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Deleted Successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Search Employee By Name
    public Employee getEmployeeByName(String employeeName) {

        String sql = "SELECT * FROM employees WHERE employee_name = ?";

        try (Connection connection = DBConnectionUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, employeeName);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                Employee employee = new Employee();

                employee.setEmployeeId(resultSet.getInt("employee_id"));
                employee.setEmployeeName(resultSet.getString("employee_name"));
                employee.setEmail(resultSet.getString("email"));
                employee.setSalary(resultSet.getDouble("salary"));
                employee.setDepartmentId(resultSet.getInt("department_id"));
                employee.setDesignation(resultSet.getString("designation"));

                return employee;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Employee and Department Join
    public void getEmployeeDepartmentDetails() {

        String sql = "SELECT e.employee_id, e.employee_name, d.department_name, e.designation, e.salary " +
                "FROM employees e " +
                "INNER JOIN department d " +
                "ON e.department_id = d.department_id";

        try (Connection connection = DBConnectionUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\n===== Employee Department Details =====");

            while (resultSet.next()) {

                System.out.println("Employee ID : " + resultSet.getInt("employee_id"));
                System.out.println("Employee Name : " + resultSet.getString("employee_name"));
                System.out.println("Department : " + resultSet.getString("department_name"));
                System.out.println("Designation : " + resultSet.getString("designation"));
                System.out.println("Salary : " + resultSet.getDouble("salary"));
                System.out.println("--------------------------------------");
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
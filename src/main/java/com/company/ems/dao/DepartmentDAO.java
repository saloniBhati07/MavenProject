package com.company.ems.dao;

import com.company.ems.model.Department;
import com.company.ems.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {

    public void addDepartment(Department department) {

        String sql = "INSERT INTO department(department_name) VALUES (?)";

        try (Connection connection = DBConnectionUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, department.getDepartmentName());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Department Added Successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Department> getAllDepartments() {

        List<Department> departments = new ArrayList<>();

        String sql = "SELECT * FROM department";

        try (Connection connection = DBConnectionUtil.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {

                Department department = new Department();

                department.setDepartmentId(resultSet.getInt("department_id"));
                department.setDepartmentName(resultSet.getString("department_name"));

                departments.add(department);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return departments;
    }

    public Department getDepartmentById(int departmentId) {

        String sql = "SELECT * FROM department WHERE department_id=?";

        try (Connection connection = DBConnectionUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, departmentId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                Department department = new Department();

                department.setDepartmentId(resultSet.getInt("department_id"));
                department.setDepartmentName(resultSet.getString("department_name"));

                return department;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
package com.company.ems.service;

import com.company.ems.dao.DepartmentDAO;
import com.company.ems.model.Department;

import java.util.List;

public class DepartmentService {

    DepartmentDAO departmentDAO = new DepartmentDAO();

    // Add Department
    public void addDepartment(Department department) {
        departmentDAO.addDepartment(department);
    }

    // View All Departments
    public List<Department> getAllDepartments() {
        return departmentDAO.getAllDepartments();
    }

    // Search Department By ID
    public Department getDepartmentById(int departmentId) {
        return departmentDAO.getDepartmentById(departmentId);
    }
}
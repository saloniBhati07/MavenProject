////package com.company.ems.main;
//
////import com.company.ems.dao.EmployeeDAO;
////
////public class Main {
////
////    public static void main(String[] args) {
////
////        EmployeeDAO employeeDAO = new EmployeeDAO();
////
////        employeeDAO.getEmployeeDepartmentDetails();
////    }
////}
////package com.company.ems.main;
////
////import com.company.ems.service.EmployeeService;
////
////public class Main {
////
////    public static void main(String[] args) {
////
////        EmployeeService employeeService = new EmployeeService();
////
////        employeeService.getEmployeeDepartmentDetails();
////    }
////}
////package com.company.ems.main;
////
////import com.company.ems.model.Department;
////import com.company.ems.model.Employee;
////import com.company.ems.service.DepartmentService;
////import com.company.ems.service.EmployeeService;
////
////public class Main {
////
////    public static void main(String[] args) {
////
////        EmployeeService employeeService = new EmployeeService();
////        DepartmentService departmentService = new DepartmentService();
////
////        // Search Employee by ID
////        System.out.println("===== Search Employee By ID =====");
////        Employee employee = employeeService.getEmployeeById(1);
////
////        if (employee != null) {
////            System.out.println(employee);
////        } else {
////            System.out.println("Employee not found.");
////        }
////
////        // Search Employee by Name
////        System.out.println("\n===== Search Employee By Name =====");
////        Employee employeeByName = employeeService.getEmployeeByName("Ajay");
////
////        if (employeeByName != null) {
////            System.out.println(employeeByName);
////        } else {
////            System.out.println("Employee not found.");
////        }
////
////        // Search Department by ID
////        System.out.println("\n===== Search Department By ID =====");
////        Department department = departmentService.getDepartmentById(1);
////
////        if (department != null) {
////            System.out.println(department);
////        } else {
////            System.out.println("Department not found.");
////        }
////    }
////}
//
//package com.company.ems.main;
//
//import com.company.ems.model.Employee;
//import com.company.ems.service.EmployeeService;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        EmployeeService employeeService = new EmployeeService();
//
//        Employee employee = new Employee();
//
//        employee.setEmployeeName("");
//        employee.setEmail("abcgmail.com");
//        employee.setSalary(5000);
//        employee.setDepartmentId(100);
//        employee.setDesignation("Developer");
//
//        employeeService.addEmployee(employee);
//    }
//}

package com.company.ems.main;

import com.company.ems.model.Department;
import com.company.ems.model.Employee;
import com.company.ems.service.DepartmentService;
import com.company.ems.service.EmployeeService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        EmployeeService employeeService = new EmployeeService();
        DepartmentService departmentService = new DepartmentService();

        int choice;

        do {

            System.out.println("\n========== Employee Management System ==========");
            System.out.println("1. Add Department");
            System.out.println("2. View Departments");
            System.out.println("3. Add Employee");
            System.out.println("4. View Employees");
            System.out.println("5. Search Employee");
            System.out.println("6. Update Employee");
            System.out.println("7. Delete Employee");
            System.out.println("8. Employee Department Details");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    scanner.nextLine();

                    Department department = new Department();

                    System.out.print("Enter Department Name: ");
                    department.setDepartmentName(scanner.nextLine());

                    departmentService.addDepartment(department);
                    break;

                case 2:

                    List<Department> departments = departmentService.getAllDepartments();

                    for (Department d : departments) {
                        System.out.println(d);
                    }

                    break;

                case 3:

                    scanner.nextLine();

                    Employee employee = new Employee();

                    System.out.print("Employee Name: ");
                    employee.setEmployeeName(scanner.nextLine());

                    System.out.print("Email: ");
                    employee.setEmail(scanner.nextLine());

                    System.out.print("Salary: ");
                    employee.setSalary(scanner.nextDouble());

                    System.out.print("Department ID: ");
                    employee.setDepartmentId(scanner.nextInt());

                    scanner.nextLine();

                    System.out.print("Designation: ");
                    employee.setDesignation(scanner.nextLine());

                    employeeService.addEmployee(employee);

                    break;

                case 4:

                    List<Employee> employees = employeeService.getAllEmployees();

                    for (Employee e : employees) {
                        System.out.println(e);
                    }

                    break;

                case 5:

                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();

                    Employee emp = employeeService.getEmployeeById(id);

                    if (emp != null) {
                        System.out.println(emp);
                    } else {
                        System.out.println("Employee Not Found.");
                    }

                    break;

                case 6:

                    Employee updateEmployee = new Employee();

                    System.out.print("Employee ID: ");
                    updateEmployee.setEmployeeId(scanner.nextInt());

                    scanner.nextLine();

                    System.out.print("Employee Name: ");
                    updateEmployee.setEmployeeName(scanner.nextLine());

                    System.out.print("Email: ");
                    updateEmployee.setEmail(scanner.nextLine());

                    System.out.print("Salary: ");
                    updateEmployee.setSalary(scanner.nextDouble());

                    System.out.print("Department ID: ");
                    updateEmployee.setDepartmentId(scanner.nextInt());

                    scanner.nextLine();

                    System.out.print("Designation: ");
                    updateEmployee.setDesignation(scanner.nextLine());

                    employeeService.updateEmployee(updateEmployee);

                    break;

                case 7:

                    System.out.print("Enter Employee ID: ");
                    int employeeId = scanner.nextInt();

                    employeeService.deleteEmployee(employeeId);

                    break;

                case 8:

                    employeeService.getEmployeeDepartmentDetails();

                    break;

                case 9:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        scanner.close();
    }
}
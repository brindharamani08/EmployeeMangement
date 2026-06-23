package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService employeeService = new EmployeeService();

        System.out.println("===== Employee Management =====");
        System.out.println("1. Store Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Fetch One Employee");
        System.out.println("4. Fetch All Employees");
        System.out.println("5. Delete Employee");
        System.out.println("Enter your choice:");

        int option = sc.nextInt();

        switch (option) {

        case 1:
            // Store Employee
            System.out.println("Enter Employee ID:");
            int empId = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Employee Name:");
            String empName = sc.nextLine();

            System.out.println("Enter Designation:");
            String desig = sc.nextLine();

            boolean saveResult =
                    employeeService.saveEmployee(
                            empId,
                            empName,
                            desig);

            if (saveResult)
                System.out.println("Employee Saved Successfully");
            else
                System.out.println("Employee Save Failed");

            break;

        case 2:
            // Update Employee
            System.out.println("Enter Employee ID:");
            empId = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter New Employee Name:");
            empName = sc.nextLine();

            System.out.println("Enter New Designation:");
            desig = sc.nextLine();

            boolean updateResult =
                    employeeService.updateEmployee(
                            empId,
                            empName,
                            desig);

            if (updateResult)
                System.out.println("Employee Updated Successfully");
            else
                System.out.println("Employee Update Failed");

            break;

        case 3:
            // Fetch One Employee
            System.out.println("Enter Employee ID:");
            String searchId = sc.next();

            Employee emp =
                    employeeService.getEmployee(searchId);

            if (emp != null) {

                System.out.println("Employee Details");
                System.out.println("ID : " + emp.getEmpId());
                System.out.println("Name : " + emp.getEmpName());
                System.out.println("Designation : " + emp.getDesignation());

            } else {

                System.out.println("Employee Not Found");
            }

            break;

        case 4:
            // Fetch All Employees
            ArrayList<Employee> employees =
                    employeeService.getAllEmployees();

            if (employees.isEmpty()) {

                System.out.println("No Records Found");

            } else {

                for (Employee e : employees) {

                    System.out.println(
                            e.getEmpId() + " "
                            + e.getEmpName() + " "
                            + e.getDesignation());
                }
            }

            break;

        case 5:
            // Delete Employee
            System.out.println("Enter Employee ID:");
            String deleteId = sc.next();

            boolean deleteResult =
                    employeeService.deleteEmployee(deleteId);

            if (deleteResult)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Delete Failed");

            break;

        default:
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
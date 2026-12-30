
package com.controller;

import java.util.List;
import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {

    public static void main(String[] args) {

        EmployeeService es = new EmployeeService();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== EMPLOYEE CRUD OPERATIONS =====");

            System.out.println("1. Insert Data");
            System.out.println("2. Display Data");
            System.out.println("3. Update Data");
            System.out.println("4. Delete Data");
            System.out.println("5. Exit");

            System.out.println("Enter Your Choice:");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.println("Enter ur id");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter ur name");
                String name = sc.nextLine();

                System.out.println("Enter ur city");
                String city = sc.nextLine();

                System.out.println("Enter ur exp");
                int exp = sc.nextInt();

                Employee e = new Employee(id, name, city, exp);

                System.out.println(es.insertData(e));

                break;

            case 2:

                List<Employee> list = es.displayData();

                if (list.isEmpty()) {
                    System.out.println("No Data Found!");
                } else {
                    for (Employee emp : list) {
                        System.out.println(emp);
                    }
                }

                break;

            case 3:

                System.out.println("Enter Employee ID:");
                int updateId = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter New Name:");
                String newName = sc.nextLine();

                System.out.println("Enter New City:");
                String newCity = sc.nextLine();

                System.out.println("Enter New Experience:");
                int newExp = sc.nextInt();

                Employee updateEmp = new Employee(
                        updateId, newName, newCity, newExp);

                System.out.println(
                        es.updateData(updateEmp, updateId));

                break;

            case 4:

                System.out.println("Enter Employee ID:");
                int deleteId = sc.nextInt();

                System.out.println(es.deleteData(deleteId));

                break;

            case 5:

                System.out.println("Thank You!");
                sc.close();
                return;

            default:

                System.out.println("Invalid Choice!");
            }
        }
    }
}

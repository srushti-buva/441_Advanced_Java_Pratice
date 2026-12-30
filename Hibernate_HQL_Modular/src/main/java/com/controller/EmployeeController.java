package com.controller;



import java.util.List;

import java.util.Scanner;



import com.entity.Employee;

import com.service.EmployeeService;



public class EmployeeController {



    public static void main(String[] args) {



        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();



        while (true) {



            System.out.println("\n===== EMPLOYEE CRUD =====");

            System.out.println("1. Insert Employee");

            System.out.println("2. Display Employees");

            System.out.println("3. Update Employee City");

            System.out.println("4. Delete Employee");

            System.out.println("5. Exit");



            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();



            switch (choice) {



            case 1:

                System.out.print("Enter Employee ID: ");

                int id = sc.nextInt();



                sc.nextLine();



                System.out.print("Enter Name: ");

                String name = sc.nextLine();



                System.out.print("Enter City: ");

                String city = sc.nextLine();



                System.out.print("Enter Experience: ");

                int exp = sc.nextInt();



                Employee e = new Employee(id, name, city, exp);



                System.out.println(service.insertData(e));

                break;



            case 2:

                List<Employee> list = service.getData();



                for (Employee emp : list) {

                    System.out.println(emp);

                }

                break;



            case 3:

                System.out.print("Enter Employee ID: ");

                int updateId = sc.nextInt();



                sc.nextLine();



                System.out.print("Enter New City: ");

                String newCity = sc.nextLine();



                System.out.println(

                        service.updateData(updateId, newCity));

                break;



            case 4:

                System.out.print("Enter Employee ID: ");

                int deleteId = sc.nextInt();



                System.out.println(

                        service.deleteData(deleteId));

                break;



            case 5:

                System.out.println("Thank you!");

                sc.close();

                return;



            default:

                System.out.println("Invalid choice!");

            }

        }

    }

}
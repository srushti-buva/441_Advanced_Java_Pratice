
package com.controller;

import java.util.Scanner;

import com.pojo.Student;
import com.service.Student_Service;

public class StudentController {

    // INSERT
    public void insertData() throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter ur ID");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter ur name");
        String name = sc.nextLine();

        System.out.println("Enter ur city");
        String city = sc.nextLine();

        Student std = new Student(id, name, city);

        Student_Service ss = new Student_Service();
        ss.insertData(std);

        System.out.println(std);

        sc.close();
    }

    // UPDATE
    public void updateData() throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your city:");
        String city = sc.nextLine();

        Student std = new Student(id, name, city);

        Student_Service ss = new Student_Service();
        ss.updateData(std);

        System.out.println(std);

        sc.close();
    }

    // DELETE
    public void deleteData() throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your ID:");
        int id = sc.nextInt();

        Student_Service ss = new Student_Service();
        ss.deleteData(id);

        sc.close();
    }

    // MAIN METHOD
    public static void main(String[] args) throws Exception {

        StudentController sc = new StudentController();

        sc.insertData();

        // sc.updateData();
        // sc.deleteData();
    }
}

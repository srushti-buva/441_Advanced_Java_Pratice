
package com.main;

import java.util.Scanner;

import com.controller.CustomerController;

public class MainClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerController controller =
                new CustomerController();

        System.out.println("1. Add Customer");
        System.out.println("2. Display Customer");

        System.out.println("Enter your choice:");

        int choice = sc.nextInt();

        switch (choice) {

        case 1:
            controller.addCustomer();
            break;

        case 2:
            controller.displayCustomer();
            break;

        default:
            System.out.println("Invalid Choice");
        }

        controller.close();
        sc.close();
    }
}

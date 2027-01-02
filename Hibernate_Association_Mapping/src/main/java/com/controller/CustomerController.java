
package com.controller;

import java.util.Scanner;

import com.entity.Customer;
import com.entity.CustomerProfile;
import com.entity.Orders;
import com.entity.Product;
import com.service.CustomerService;

public class CustomerController {

    Scanner sc = new Scanner(System.in);

    CustomerService service = new CustomerService();

    public void addCustomer() {

        Customer c = new Customer();

        System.out.println("Enter First Name:");
        c.setFirstName(sc.nextLine());

        System.out.println("Enter Last Name:");
        c.setLastName(sc.nextLine());

        System.out.println("Enter Email:");
        c.setEmail(sc.nextLine());

        System.out.println("Enter Mobile:");
        c.setMobile(sc.nextLine());

        System.out.println("Enter Gender:");
        c.setGender(sc.nextLine());

        System.out.println("Enter Age:");
        c.setAge(Integer.parseInt(sc.nextLine()));

        System.out.println("Enter City:");
        c.setCity(sc.nextLine());

        System.out.println("Enter State:");
        c.setState(sc.nextLine());

        System.out.println("Enter Country:");
        c.setCountry(sc.nextLine());

        System.out.println("Enter Pincode:");
        c.setPincode(sc.nextLine());

        System.out.println("Enter Address:");
        c.setAddress(sc.nextLine());

        System.out.println("Enter Occupation:");
        c.setOccupation(sc.nextLine());

        System.out.println("Enter Company Name:");
        c.setCompanyName(sc.nextLine());

        System.out.println("Enter Salary:");
        c.setSalary(Double.parseDouble(sc.nextLine()));

        System.out.println("Enter Registration Date:");
        c.setRegistrationDate(sc.nextLine());

        System.out.println("Enter Status:");
        c.setStatus(sc.nextLine());

        // ONE-TO-ONE

        CustomerProfile profile = new CustomerProfile();

        System.out.println("Enter Date of Birth:");
        profile.setDateOfBirth(sc.nextLine());

        System.out.println("Enter Qualification:");
        profile.setQualification(sc.nextLine());

        System.out.println("Enter Occupation Details:");
        profile.setOccupationDetails(sc.nextLine());

        c.setProfile(profile);
        profile.setCustomer(c);

        // ONE-TO-MANY and MANY-TO-ONE

        Orders order = new Orders();

        System.out.println("Enter Order Date:");
        order.setOrderDate(sc.nextLine());

        System.out.println("Enter Order Amount:");
        order.setAmount(Double.parseDouble(sc.nextLine()));

        System.out.println("Enter Order Status:");
        order.setOrderStatus(sc.nextLine());

        order.setCustomer(c);
        c.getOrders().add(order);

        // MANY-TO-MANY

        Product product = new Product();

        System.out.println("Enter Product Name:");
        product.setProductName(sc.nextLine());

        System.out.println("Enter Product Price:");
        product.setPrice(Double.parseDouble(sc.nextLine()));

        System.out.println("Enter Product Category:");
        product.setCategory(sc.nextLine());

        c.getProducts().add(product);
        product.getCustomers().add(c);

        // SAVE CUSTOMER

        service.addCustomer(c);
    }

    public void displayCustomer() {

        System.out.println("Enter Customer ID:");
        int id = Integer.parseInt(sc.nextLine());

        Customer c = service.displayCustomer(id);

        if (c != null) {

            System.out.println("Customer ID: " + c.getCustomerId());
            System.out.println("Name: " + c.getFirstName());
            System.out.println("Email: " + c.getEmail());

            System.out.println("Profile: " +
                c.getProfile().getQualification());

            System.out.println("Orders: " +
                c.getOrders().size());

            System.out.println("Products: " +
                c.getProducts().size());

        } else {

            System.out.println("Customer not found");
        }
    }

    public void close() {
        service.close();
    }
}

package com.main;



import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;



import com.tka.Mobile;

import com.tka.User;



public class MainClass {



    public static void main(String[] args) {



        Configuration cfg = new Configuration();

        cfg.configure();



        cfg.addAnnotatedClass(Mobile.class);

        cfg.addAnnotatedClass(User.class);



        SessionFactory sf = cfg.buildSessionFactory();



        Session ss = sf.openSession();



        Transaction tr = ss.beginTransaction();



        Mobile mobile = new Mobile(

            1002,

            "Vivo",

            "V30",

            "512GB",

            "Blue",

            35000.0,

            "Snapdragon",

            "12GB",

            "5000mAh",

            "AMOLED",

            "50MP",

            "Android",

            "5G",

            "Dual SIM",

            "2026",

            "1 Year",

            "USB Type-C",

            "190g",

            "164x75x8mm",

            "India"

        );



        ss.persist(mobile);



        User user = new User(

            3,

            "Ram",

            "ram@gmail.com",

            "ram123",

            "Pune",

            "Maharashtra",

            "India",

            "411001",

            "9876543210",

            "Male",

            25,

            "2002-05-10",

            "Pune",

            "Developer",

            "ABC Company",

            "BTech",

            "Indian",

            "O+",

            "2027-01-02",

            "Temporary data",

            mobile

        );



        ss.persist(user);



        tr.commit();



        ss.close();

        sf.close();



        System.out.println("Inserted successfully...");

    }

}
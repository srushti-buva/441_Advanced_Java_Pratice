package com.dao;



import java.util.List;



import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;



import com.entity.Employee;



public class EmployeeDao {



    // Create SessionFactory

    private static final SessionFactory factory =

            new Configuration()

            .configure("hibernate.cfg.xml")

            .addAnnotatedClass(Employee.class)

            .buildSessionFactory();



    // INSERT

    public String insertData(Employee e) {



        Session ss = factory.openSession();

        Transaction tx = null;



        try {

            tx = ss.beginTransaction();



            ss.persist(e);



            tx.commit();



            return "Employee inserted successfully";



        } catch (Exception ex) {



            if (tx != null) {

                tx.rollback();

            }



            ex.printStackTrace();

            return "Employee insertion failed";



        } finally {

            ss.close();

        }

    }



    // READ

    public List<Employee> getData() {



        Session ss = factory.openSession();



        try {



            List<Employee> list = ss

                    .createQuery("from Employee", Employee.class)

                    .getResultList();



            return list;



        } finally {

            ss.close();

        }

    }



    // UPDATE

    public String updateData(int id, String city) {



        Session ss = factory.openSession();

        Transaction tx = null;



        try {



            tx = ss.beginTransaction();



            int count = ss.createMutationQuery(

                    "update Employee set city = :city where empId = :id")

                    .setParameter("city", city)

                    .setParameter("id", id)

                    .executeUpdate();



            tx.commit();



            if (count > 0) {

                return "Employee updated successfully";

            } else {

                return "Employee not found";

            }



        } catch (Exception ex) {



            if (tx != null) {

                tx.rollback();

            }



            ex.printStackTrace();

            return "Employee update failed";



        } finally {

            ss.close();

        }

    }



    // DELETE

    public String deleteData(int id) {



        Session ss = factory.openSession();

        Transaction tx = null;



        try {



            tx = ss.beginTransaction();



            int count = ss.createMutationQuery(

                    "delete from Employee where empId = :id")

                    .setParameter("id", id)

                    .executeUpdate();



            tx.commit();



            if (count > 0) {

                return "Employee deleted successfully";

            } else {

                return "Employee not found";

            }



        } catch (Exception ex) {



            if (tx != null) {

                tx.rollback();

            }



            ex.printStackTrace();

            return "Employee deletion failed";



        } finally {

            ss.close();

        }

    }



    // CLOSE SESSION FACTORY

    public void closeFactory() {

        factory.close();

    }

}
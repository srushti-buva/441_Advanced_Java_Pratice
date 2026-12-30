
package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.entity.Employee;
import com.util.HibernateUtil;

public class EmployeeDao {

    // INSERT
    public String InsertData(Employee e) {

        Transaction tr = null;

        try (Session ss = HibernateUtil.getFactory().openSession()) {

            tr = ss.beginTransaction();

            ss.persist(e);

            tr.commit();

            return "Inserted Successfully!";
        }
        catch (Exception ex) {

            if (tr != null) {
                tr.rollback();
            }

            ex.printStackTrace();
            return "Insert Failed!";
        }
    }

    // DISPLAY
    public List<Employee> displayData() {

        try (Session ss = HibernateUtil.getFactory().openSession()) {

            return ss.createQuery(
                "from Employee", Employee.class
            ).list();
        }
    }

    // UPDATE
    public String updateData(Employee e, int empId) {

        Transaction tr = null;

        try (Session ss = HibernateUtil.getFactory().openSession()) {

            tr = ss.beginTransaction();

            Employee emp = ss.get(Employee.class, empId);

            if (emp != null) {

                emp.setName(e.getName());
                emp.setCity(e.getCity());
                emp.setExp(e.getExp());

                tr.commit();

                return "Updated Successfully!";
            }

            tr.rollback();
            return "Employee Not Found!";
        }
    }

    // DELETE
    public String deleteData(int empId) {

        Transaction tr = null;

        try (Session ss = HibernateUtil.getFactory().openSession()) {

            tr = ss.beginTransaction();

            Employee emp = ss.get(Employee.class, empId);

            if (emp != null) {

                ss.remove(emp);

                tr.commit();

                return "Deleted Successfully!";
            }

            tr.rollback();
            return "Employee Not Found!";
        }
    }
}

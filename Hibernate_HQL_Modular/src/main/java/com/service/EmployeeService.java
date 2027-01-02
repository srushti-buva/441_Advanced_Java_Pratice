package com.service;



import java.util.List;



import com.dao.EmployeeDao;

import com.entity.Employee;



public class EmployeeService {



    EmployeeDao dao = new EmployeeDao();



    // INSERT

    public String insertData(Employee e) {

        return dao.insertData(e);

    }



    // READ

    public List<Employee> getData() {

        return dao.getData();

    }



    // UPDATE

    public String updateData(int id, String city) {

        return dao.updateData(id, city);

    }



    // DELETE

    public String deleteData(int id) {

        return dao.deleteData(id);

    }

}
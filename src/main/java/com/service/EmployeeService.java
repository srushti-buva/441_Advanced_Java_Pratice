package com.service;

import java.util.List;

import com.dao.EmployeeDao;
import com.entity.Employee;

public class EmployeeService {

    EmployeeDao dao = new EmployeeDao();

    // INSERT
    public String insertData(Employee e) {
        return dao.InsertData(e);
    }

    // DISPLAY
    public List<Employee> displayData() {
        return dao.displayData();
    }

    // UPDATE
    public String updateData(Employee e, int empId) {
        return dao.updateData(e, empId);
    }

    // DELETE
    public String deleteData(int empId) {
        return dao.deleteData(empId);
    }
}

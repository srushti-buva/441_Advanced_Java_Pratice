package com.service;

import com.dao.Dao;
import com.pojo.Student;

public class Student_Service {

    // INSERT
    public void insertData(Student std) throws Exception {

        Dao ss = new Dao();
        ss.insertData(std);
    }

    // UPDATE
    public void updateData(Student std) throws Exception {

        Dao ss = new Dao();
        ss.updateData(std);
    }

    // DELETE
    public void deleteData(int id) throws Exception {

        Dao ss = new Dao();
        ss.deleteData(id);
    }
}
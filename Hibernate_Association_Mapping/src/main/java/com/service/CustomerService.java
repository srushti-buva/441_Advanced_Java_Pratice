
package com.service;

import com.dao.CustomerDao;
import com.entity.Customer;

public class CustomerService {

    CustomerDao dao = new CustomerDao();

    public void addCustomer(Customer c) {

        dao.insertCustomer(c);

    }

    public Customer displayCustomer(int id) {

        return dao.getCustomer(id);

    }

    public void close() {

        dao.closeFactory();

    }
}

package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/second")
public class MyServlet2 extends GenericServlet {

    @Override
    public void service(ServletRequest req,
                        ServletResponse res)
                        throws ServletException, IOException {

        PrintWriter out = res.getWriter();

        out.println("Hello from GenericServlet");
    }
}
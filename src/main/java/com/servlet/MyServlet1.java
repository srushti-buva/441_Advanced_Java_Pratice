package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/first")
public class MyServlet1 implements Servlet {

    public void init(ServletConfig config) throws ServletException {
        System.out.println("Servlet Initialized");
    }

    public void service(ServletRequest req,
                        ServletResponse res)
                        throws ServletException, IOException {

        PrintWriter out = res.getWriter();

        out.println("Hello from Servlet Interface");
    }

    public void destroy() {
        System.out.println("Servlet Destroyed");
    }

    public ServletConfig getServletConfig() {
        return null;
    }

    public String getServletInfo() {
        return "My First Servlet";
    }
}
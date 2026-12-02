package com.asher.servlet;

/*
Write an HTTP servlet that uses @WebInitParam to configure servlet-only initialization parameters ("department" and "semester") and outputs them in plain text on a GET request.

Hint =>
1. Annotate the servlet with @WebServlet mapped to "/student-config" and define "department" and "semester" via @WebInitParam.
2. Override doGet() to handle incoming HTTP GET requests.
3. Read the initialization parameters from ServletConfig using getServletConfig().getInitParameter().
4. Set the response content type to plain text and print the department and semester values.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;

import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletException;



// Map this servlet to "/student-config" with servlet-only initialization parameters
@WebServlet(
    urlPatterns = "/student-config",
    initParams = {
        // Define department and semester init parameters accessible only to this servlet
        @WebInitParam(name = "department", value = "Computer Science"),
        @WebInitParam(name = "semester", value = "6")
    }
)
// Servlet demonstrating retrieval of servlet-scoped ServletConfig init parameters
public class Servelt_Config_only_15 extends HttpServlet {

    // Handle HTTP GET requests
    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse res
    ) throws IOException {

        // Read the "department" initialization parameter from ServletConfig
        String department = getServletConfig()
                .getInitParameter("department");

        // Read the "semester" initialization parameter from ServletConfig
        String semester = getServletConfig()
                .getInitParameter("semester");

        // Set the response content type to UTF-8 plain text
        res.setContentType("text/plain;charset=UTF-8");

        // Write the department and semester values to the response
        res.getWriter().println("Department: " + department);
        res.getWriter().println("Semester: " + semester);
    }
}
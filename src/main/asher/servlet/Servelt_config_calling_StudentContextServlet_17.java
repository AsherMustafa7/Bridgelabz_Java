package com.asher.servlet;

/*
Write a servlet program to retrieve shared application-level attributes from the ServletContext and display them as a plain text response.

Hint =>
1. Map the servlet to the "/student-context" URL pattern using @WebServlet.
2. Override the doGet method to handle HTTP GET requests.
3. Obtain the ServletContext object using getServletContext().
4. Retrieve the "applicationName" and "college" attributes from the context.
5. Set the response content type to plain text with UTF-8 encoding and write the attributes to the response.

* Author: Asher Mustafa
* Date: 03-11-2026
*/


import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to the /student-context URL endpoint
@WebServlet("/student-context")
// Servlet class that reads shared attributes from the ServletContext
public class Servelt_config_calling_StudentContextServlet_17 extends HttpServlet {

    // Handle HTTP GET requests to display ServletContext attributes
    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse res
    ) throws IOException {

        // Retrieve the shared ServletContext for the web application
        ServletContext context = getServletContext();

        // Fetch the applicationName attribute stored in ServletContext
        String applicationName =
            (String) context.getAttribute("applicationName");

        // Fetch the college attribute stored in ServletContext
        String college =
            (String) context.getAttribute("college");

        // Set the response content type to plain text with UTF-8 encoding
        res.setContentType("text/plain;charset=UTF-8");

        // Write the application name and college name to the HTTP response
        res.getWriter().println("Application: " + applicationName);
        res.getWriter().println("College: " + college);
    }
}
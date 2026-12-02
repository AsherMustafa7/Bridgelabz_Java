package com.asher.servlet;

/*
Write an HTTP servlet that initializes shared application-level attributes in ServletContext during init() and confirms completion of setup on a GET request.

Hint =>
1. Map the servlet to the "/setup" URL pattern using @WebServlet.
2. Override init() to obtain ServletContext via getServletContext().
3. Store "applicationName" and "college" as application-wide attributes using setAttribute().
4. Override doGet() to return a plain-text confirmation message indicating that setup is completed.

* Author: Asher Mustafa
* Date: 03-11-2026
*/



import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to the "/setup" URL endpoint
@WebServlet("/setup")
// Servlet that initializes application-wide attributes in ServletContext
public class Servelet_Context_ApplicationSetupServlet_16 extends HttpServlet {

    // Called once when the servlet is initialized to configure shared context attributes
    @Override
    public void init() {

        // Retrieve the shared ServletContext for the web application
        ServletContext context = getServletContext();

        // Store the application name attribute in the shared ServletContext
        context.setAttribute(
            "applicationName",
            "Student Management System"
        );

        // Store the college attribute in the shared ServletContext
        context.setAttribute(
            "college",
            "SRMIST"
        );

        // Log confirmation that the application context attributes were configured
        System.out.println("Application context configured!");
    }

    // Handle HTTP GET requests to confirm application setup
    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse res
    ) throws IOException {

        // Set the response content type to UTF-8 plain text
        res.setContentType("text/plain;charset=UTF-8");

        // Write setup completion confirmation to the response
        res.getWriter().println("Application setup completed.");
    }
}
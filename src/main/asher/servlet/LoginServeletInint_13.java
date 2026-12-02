package com.asher.servlet;

/*
Write an HTTP servlet configured with @WebInitParam initialization parameters and display those servlet-specific configuration values on a GET request.

Hint =>
1. Configure @WebServlet with urlPatterns "/login-config" and @WebInitParam entries for "adminName" and "applicationName".
2. Override doGet() to handle incoming HTTP GET requests.
3. Read each initialization parameter using getServletConfig().getInitParameter().
4. Set the response content type to plain text and print the application name and administrator name.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to "/login-config" with servlet-specific initialization parameters
@WebServlet(
    urlPatterns = "/login-config",
    initParams = {
        // Define adminName and applicationName init parameters for ServletConfig
        @WebInitParam(name = "adminName", value = "Asher"),
        @WebInitParam(name = "applicationName", value = "Student Portal")
    }
)
// Servlet demonstrating retrieval of servlet-level init parameters via ServletConfig
public class LoginServeletInint_13 extends HttpServlet {

    // Handle HTTP GET requests
    @Override
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException 
    {

        // Retrieve the "adminName" init parameter from ServletConfig
        String adminName = getServletConfig().getInitParameter("adminName");

        // Retrieve the "applicationName" init parameter from ServletConfig
        String applicationName = getServletConfig().getInitParameter("applicationName");

        // Set the response content type to UTF-8 plain text
        res.setContentType("text/plain;charset=UTF-8");

        // Obtain the PrintWriter to write the plain-text response
        PrintWriter out = res.getWriter();

        // Output the configured application name and administrator name
        out.println("Application: " + applicationName);
        out.println("Administrator: " + adminName);
    }
}
package com.asher.servlet;

/*
Write an HTTP servlet that processes a login form submission via POST by reading the "username" and "password" request parameters and returning an HTML confirmation page.

Hint =>
1. Extend HttpServlet and override doPost() to process submitted login form data.
2. Read the "username" and "password" parameters from HttpServletRequest using getParameter().
3. Set the response content type to "text/html" and obtain a PrintWriter.
4. Write an HTML confirmation showing the submitted username and confirming receipt of the password.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.annotation.WebServlet; // interface
import jakarta.servlet.http.HttpServlet; // abstract class
import jakarta.servlet.http.HttpServletRequest; // interface
import jakarta.servlet.http.HttpServletResponse;



 
// Servlet that handles login form submissions via HTTP POST
public class LoginServlet extends HttpServlet
{
    // Handle HTTP POST requests containing login credentials
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        


        // Extract the "username" parameter submitted from the login form
        String username= req.getParameter("username");
        // Extract the "password" parameter submitted from the login form
        String password= req.getParameter("password");
        // Set the HTTP response content type to HTML
        res.setContentType("text/html");
        // Obtain the PrintWriter to send HTML content back to the client
        PrintWriter out = res.getWriter();
        // Write HTML confirmation displaying the submitted username without exposing the password
        out.println("<h1>Login Form Submitted</h1>");
        out.println("<p>Username: " + username + "</p>");
        out.println("<p>Password received successfully.</p>");


        
        
    }
}

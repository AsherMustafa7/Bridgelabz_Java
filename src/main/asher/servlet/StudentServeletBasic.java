package com.asher.servlet;

/*
Write a basic servlet program that reads student name and age query parameters from an HTTP GET request and displays them in the response.

Hint =>
1. Map the servlet to the "/StudentBasic" URL pattern using @WebServlet.
2. Override the doGet method to handle HTTP GET requests.
3. Set the response content type to text/html.
4. Retrieve the "name" and "age" parameters from the HttpServletRequest.
5. Write the student name and age to the HTTP response using PrintWriter.

* Author: Asher Mustafa
* Date: 03-11-2026
*/
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to the /StudentBasic URL endpoint
@WebServlet("/StudentBasic")
// Basic servlet class to display student query parameters
public class StudentServeletBasic extends HttpServlet
{
    // Handle HTTP GET requests with name and age query parameters
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        // Set the response content type to HTML
        res.setContentType("text/html");
        // Retrieve the name and age parameters from the request
        String name = req.getParameter("name");
        String age = req.getParameter("age");
        // Obtain the PrintWriter to write the response output
        PrintWriter out = res.getWriter();

        // Output the student name and age to the client
        out.println("Student Name : "+ name+ " Age : "+age);
        
    }
}
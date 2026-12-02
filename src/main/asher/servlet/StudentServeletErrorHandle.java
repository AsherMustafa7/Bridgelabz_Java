package com.asher.servlet;

/*
Write a servlet program that validates required student name and age query parameters on an HTTP GET request, returning HTTP 400 Bad Request if missing or blank and HTTP 200 OK with HTML details when valid.

Hint =>
1. Map the servlet to the "/StudentErrorHandle" URL pattern using @WebServlet.
2. Override the doGet method and set the response content type to text/html.
3. Read the "name" and "age" query parameters from the request.
4. Check if either parameter is null or blank; if so, set status to 400 Bad Request, write an HTML error message, and return early.
5. Otherwise, set status to 200 OK and write the student details as HTML.

* Author: Asher Mustafa
* Date: 03-11-2026
*/
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to the /StudentErrorHandle URL endpoint
@WebServlet("/StudentErrorHandle")
// Servlet class that validates student query parameters and returns appropriate HTTP status codes
public class StudentServeletErrorHandle extends HttpServlet
{
    // Handle HTTP GET requests and validate required student parameters
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        // Set the response content type to HTML
        res.setContentType("text/html");
        // Extract name and age parameters from the request
        String name= req.getParameter("name");
        String age = req.getParameter("age");
        // Obtain the PrintWriter to write HTML output
        PrintWriter out = res.getWriter();
        // Validate that both name and age are present and non-blank
        if(name== null || name.isBlank() || age == null || age.isBlank())
        {
            // Return HTTP 400 Bad Request with an HTML error message
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("<h1>400 - Bad Request</h1>");
            out.println("<p>Name and Age both are required</p>");
            return;
        }
        // Set HTTP 200 OK status for valid input
        res.setStatus(HttpServletResponse.SC_OK);

        // Write the validated student details as HTML
        out.println("<h1>Student Details</h1>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Age: " + age + "</p>");
    }
}

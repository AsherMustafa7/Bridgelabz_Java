package com.asher.servlet;

/*
Write an HTTP servlet that handles student registration form submissions via POST, validates that all fields are provided and that the age is a valid non-negative integer, and returns appropriate HTTP status codes (400 or 200) with HTML responses.

Hint =>
1. Map the servlet to "/RegistrationFormFilling" using @WebServlet.
2. Override doPost() and read "StudentName", "StudentEmail", and "StudentAge" form parameters.
3. Return HTTP 400 (Bad Request) if any parameter is null or blank.
4. Parse "StudentAge" as an integer and reject negative or non-numeric values with HTTP 400.
5. If validation succeeds, set status 200 and output the registered student details in HTML.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServlet;



// Map this servlet to the "/RegistrationFormFilling" URL endpoint
@WebServlet("/RegistrationFormFilling")
// Servlet handling student registration form submissions with input validation
public class RegistrationServlet extends HttpServlet
{
    // Handle HTTP POST requests from the registration form
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)  throws IOException
    {
        // Set the HTTP response content type to HTML
        res.setContentType("text/html");
        // Retrieve student name, email, and age parameters from the request
        String name = req.getParameter("StudentName");
        String email= req.getParameter("StudentEmail");
        String age= req.getParameter("StudentAge");
        // Obtain the PrintWriter to write the HTML response
        PrintWriter out = res.getWriter();
        // Validate that none of the required fields are missing or blank
        if(name==null||name.isBlank()|| email==null||email.isBlank()|| age==null||age.isBlank())
        {
            // Return HTTP 400 Bad Request when required fields are empty
            res.setStatus(400);
            out.println("<h1>BAD REQUEST</h1>");
            out.println("<p>All Values are to be provided.</p>");
            // Stop further processing of the invalid request
            return;
        }
        // -------------------------------------------------------------------
        // Variable to store the parsed numeric student age
        int studentage;
        try
        {
            // Parse the age string into an integer
            studentage= Integer.parseInt(age);
            // Reject negative age values by throwing NumberFormatException
            if(studentage<0)
            {
                throw new NumberFormatException();
            }
        }
        catch(NumberFormatException e)
        {
            // Return HTTP 400 Bad Request when age is non-numeric or negative
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            out.println("<h1>400 - INVALID AGE</h1>");
            out.println("<p>Please enter a valid positive age.</p>");

            // Stop further processing after sending the error response
            return;
        }
        // -------------------------------------------------------------------
        // Set HTTP 200 OK status for a valid registration request
        res.setStatus(200);
        // Output confirmation heading and the submitted student details
        out.println("<h1>The request is successfull 200</h1>");
        out.println("Name: " +name);
        out.println("Email: " +email);
        out.println("Age: " +age);

        
    }
}

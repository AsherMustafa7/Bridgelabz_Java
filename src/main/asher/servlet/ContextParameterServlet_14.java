package com.asher.servlet;

/*
Write a servlet that retrieves application-wide context initialization parameters from ServletContext, deserializes a Student_9 JSON payload from an HTTP POST request, stores it as a ServletContext attribute, and outputs the retrieved details.

Hint =>
1. Map the servlet to the "/context-parameters" URL pattern using @WebServlet.
2. Override doPost() and obtain the ServletContext instance via getServletContext().
3. Read context initialization parameters ("applicationName" and "college") and write them to the plain-text response.
4. Parse the JSON request body into a Student_9 object using Jackson's ObjectMapper.
5. Store the Student_9 object in ServletContext using setAttribute(), retrieve it back with getAttribute(), and print its name, email, and age.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to the "/context-parameters" endpoint
@WebServlet("/context-parameters")
// Servlet demonstrating ServletContext init parameters and shared object attributes
public class ContextParameterServlet_14 extends HttpServlet {

    // Handle HTTP POST requests sent to this servlet
    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse res
    ) throws IOException {

        // Retrieve the shared ServletContext for the web application
        ServletContext context = getServletContext();

        // Read the "applicationName" context initialization parameter
        String applicationName =
                context.getInitParameter("applicationName");

        // Read the "college" context initialization parameter
        String college =
                context.getInitParameter("college");

        // Set the HTTP response content type to UTF-8 plain text
        res.setContentType("text/plain;charset=UTF-8");

        // Write the application name and college parameters to the response
        res.getWriter().println("Application: " + applicationName);
        res.getWriter().println("College: " + college);


        // Create a Jackson ObjectMapper to deserialize JSON into Java objects
        ObjectMapper mp = new ObjectMapper();
        // Obtain the character reader for reading the incoming request body
        BufferedReader br = req.getReader();
       
        // Deserialize the JSON request payload into a Student_9 instance
        Student_9 s1= (Student_9)mp.readValue(br, Student_9.class);
        // Store the Student_9 Java object as an application-wide context attribute
        context.setAttribute("student", s1);

        // Retrieve the stored Student_9 Java object from the ServletContext
        Student_9 s = (Student_9) context.getAttribute("student");
        // Get the PrintWriter to write the student details to the response
        PrintWriter out = res.getWriter();
        // Output the student's name, email, and age
        out.println("Name: student : "+s.getName());
        out.println("Name: Email : "+s.getEmail());
        out.println("Name: Age : "+s.getAge());
    }
}
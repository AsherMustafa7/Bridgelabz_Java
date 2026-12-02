package com.asher.servlet;

/*
Write a servlet program that creates a Student_9 object, serializes it to JSON using Jackson ObjectMapper, and sends it as the HTTP GET response.

Hint =>
1. Map the servlet to the "/student-serialize" URL pattern using @WebServlet.
2. Override doGet and set the response encoding to UTF-8 and content type to application/json.
3. Instantiate a Student_9 object and populate its name, email, and age fields.
4. Create a Jackson ObjectMapper and obtain the response PrintWriter.
5. Serialize the Student_9 object directly to the response output stream using writeValue.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;

import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletException;

// Map this servlet to the /student-serialize URL endpoint
@WebServlet("/student-serialize")
// Servlet class that serializes a Student_9 object into a JSON response
public class StudentSerializationServlet_11 extends HttpServlet
{
    // Handle HTTP GET requests to return a serialized student JSON payload
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        // Set response encoding to UTF-8 and content type to JSON
        res.setCharacterEncoding("UTF-8");
        res.setContentType("application/json");
        // Create and populate a Student_9 instance
        Student_9 s= new Student_9();
        s.setName("Asher Mustafa");
        s.setEmail("ashermustafa7@gmail.com");
        s.setAge(23);
        
        // Create Jackson ObjectMapper for JSON serialization
        ObjectMapper mp= new ObjectMapper();
        // Obtain writer to write JSON to the HTTP response
        PrintWriter out = res.getWriter();
        // Serialize the Student_9 object as JSON directly into the response writer
        mp.writeValue(out,s);
    }
}

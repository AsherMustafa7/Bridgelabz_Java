package com.asher.servlet;

/*
Write a servlet program that uses Jackson ObjectMapper to deserialize a JSON POST request into a Student_9 object, logs its fields, and returns a plain text confirmation or an HTTP 500 error on failure.

Hint =>
1. Map the servlet to the "/StudentJacksonConversion" URL pattern using @WebServlet.
2. Override doPost and set the request character encoding to UTF-8.
3. Instantiate Jackson ObjectMapper and read the request body via try-with-resources BufferedReader.
4. Deserialize the JSON into a Student_9 instance, log its fields to the console, and write them to the plain text response with HTTP 200 OK.
5. Catch any exception, set HTTP 500 Internal Server Error, and write the error message to the response and console.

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



// Map this servlet to the /StudentJacksonConversion URL endpoint
@WebServlet("/StudentJacksonConversion")
// Servlet class that deserializes Student_9 JSON using Jackson
public class StudentJson_Pair_Student10 extends HttpServlet
{
    // Handle HTTP POST requests containing Student_9 JSON data
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        // Set request character encoding to UTF-8
        req.setCharacterEncoding("UTF-8");

        // Create Jackson ObjectMapper for JSON-to-object conversion
        ObjectMapper mp= new ObjectMapper();
        // Read the incoming request stream with automatic resource cleanup
        try(BufferedReader br= req.getReader())
        {
            // Deserialize JSON into a Student_9 object
            Student_9 stdobj= mp.readValue(br,Student_9.class);
            // Log the deserialized student details to the server console
            System.out.println("Email of the Student : "+ stdobj.getEmail());
            System.out.println("Name of the Student : "+ stdobj.getName());
            System.out.println("Age of the Student : "+ stdobj.getAge());
        
            // Set response content type to plain text and status to 200 OK
            res.setContentType("text/plain;charset=UTF-8");
            res.setStatus(HttpServletResponse.SC_OK);
            // Get writer and return the deserialized student details
            PrintWriter out = res.getWriter();
            out.println("Student object was successfully deserialized");
            out.println("Email of the Student : "+ stdobj.getEmail());
            out.println("Name of the Student : "+ stdobj.getName());
            out.println("Age of the Student : "+ stdobj.getAge());
        }catch(Exception e)
        {
            // Get response writer and set HTTP 500 Internal Server Error status
            PrintWriter outerr= res.getWriter();
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            // Send error details to client and log them to the server console
            outerr.println("Exception From Asher Mustafa : "+ e.getMessage());
            System.out.println("This is a message from the Studentjson_Oain_Student_10 class that an exception ahs occured : "+ e.getMessage());
        }
       

    }
}

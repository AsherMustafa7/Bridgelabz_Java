package com.asher.servlet;

/*
Write a basic HTTP servlet that handles GET requests, displays a greeting in HTML, and reads "name" and "age" query parameters from the request.

Hint =>
1. Map the servlet to the "/hello" URL pattern using @WebServlet.
2. Override doGet() to handle incoming HTTP GET requests.
3. Set the response content type to "text/html;charset=UTF-8" and obtain a PrintWriter.
4. Retrieve the "name" and "age" parameters using request.getParameter() and print them in the HTML response.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


// Map this servlet to the "/hello" URL endpoint
@WebServlet("/hello")
// Basic HTTP servlet handling GET requests and query parameters
public class HelloServlet extends HttpServlet {

    // Handle HTTP GET requests
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws IOException 
    {

        // Set the response content type to HTML with UTF-8 encoding
        response.setContentType("text/html;charset=UTF-8");
        // Obtain the PrintWriter to send character output to the client
        PrintWriter out = response.getWriter();
        // Write an HTML heading greeting to the response
        out.println("<h1>Hello from my first Servlet!</h1>");
        // Retrieve the "name" query parameter from the request
        String name= request.getParameter("name");
        // Retrieve the "age" query parameter from the request
        String age= request.getParameter("age");
        // Output the received name and age values to the client
        out.println("Name : "+ name+ " Age : "+ age);
    }
}
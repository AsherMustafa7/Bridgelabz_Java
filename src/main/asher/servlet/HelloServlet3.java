package com.asher.servlet;

/*
Write an HTTP servlet that handles both GET and POST requests on the same endpoint and returns distinct HTML responses for each method.

Hint =>
1. Map the servlet to the "/hello3" URL pattern using @WebServlet.
2. Override doGet() to set the HTML content type and return a response indicating a GET request.
3. Override doPost() to set the HTML content type and return a response indicating a POST request.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to the "/hello3" URL endpoint
@WebServlet("/hello3")
// Servlet demonstrating handling of both HTTP GET and HTTP POST requests
public class HelloServlet3 extends HttpServlet {

    // Handle HTTP GET requests for retrieving information
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws IOException {

        // Set the response content type to HTML with UTF-8 encoding
        response.setContentType("text/html;charset=UTF-8");

        // Obtain the PrintWriter to send HTML output to the client
        PrintWriter out = response.getWriter();

        // Write HTML response confirming a GET request
        out.println("<h1>This is a GET request!</h1>");
        out.println("<p>We are retrieving information.</p>");
    }
    // We won't be able to test the POST request directly in a browser URL bar because it requires a form or HTTP client
    // Handle HTTP POST requests for submitting information
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws IOException {

        // Set the response content type to HTML with UTF-8 encoding
        response.setContentType("text/html;charset=UTF-8");

        // Obtain the PrintWriter to send HTML output to the client
        PrintWriter out = response.getWriter();

        // Write HTML response confirming a POST request
        out.println("<h1>This is a POST request!</h1>");
        out.println("<p>We have submitted information.</p>");
    }
}

package com.asher.servlet;

/*
Write an HTTP servlet that demonstrates the servlet lifecycle methods: init(), doGet(), and destroy().

Hint =>
1. Map the servlet to the "/hello2" URL pattern using @WebServlet.
2. Override init() to log a message when the servlet is initialized by the container.
3. Override doGet() to log each GET request and return an HTML response describing the lifecycle demonstration.
4. Override destroy() to log a message when the servlet is taken out of service.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to the "/hello2" URL endpoint
@WebServlet("/hello2")
// Servlet demonstrating the Jakarta Servlet lifecycle (init, doGet, destroy)
public class HelloServlet2 extends HttpServlet {

    // Called once by the servlet container when the servlet is initialized
    @Override
    public void init() throws ServletException {
        // Log servlet initialization to the server console
        System.out.println("Servlet initialized!");
    }

    // Handle HTTP GET requests sent to this servlet
    @Override
    protected void doGet(
        
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        // Log receipt of a GET request to the server console
        System.out.println("GET request received!");

        // Set the response content type to HTML with UTF-8 encoding
        response.setContentType("text/html;charset=UTF-8");

        // Obtain the PrintWriter to write the HTML response
        PrintWriter out = response.getWriter();

        // Write HTML content confirming the servlet lifecycle demonstration
        out.println("<h1>Hello from my first Servlet 2 How have you been!</h1>");
        out.println("<p>Servlet Lifecycle Demonstration</p>");
    }

    // Called once by the servlet container before the servlet is destroyed
    @Override
    public void destroy() {
        // Log servlet destruction to the server console
        System.out.println("Servlet destroyed!");
    }
}
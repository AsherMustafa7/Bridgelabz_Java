
package com.asher.servlet;

/*
Write a servlet program that reads raw JSON data from an HTTP POST request body, prints it to the server console, and returns a JSON success response.

Hint =>
1. Map the servlet to the "/student-json" URL pattern using @WebServlet.
2. Override doPost and set the request character encoding to UTF-8.
3. Read all lines from the request BufferedReader into a StringBuilder.
4. Print the received JSON body to the server console.
5. Set the response content type to application/json with HTTP 200 OK and write a JSON success message.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Map this servlet to the /student-json URL endpoint
@WebServlet("/student-json")
// Servlet class that receives raw JSON via POST and responds with JSON
public class StudentJsonServlet_8 extends HttpServlet {

    // Handle HTTP POST requests containing a JSON body
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws IOException {

        // Tell the Servlet container that we expect UTF-8 encoded JSON input
        req.setCharacterEncoding("UTF-8");

        // Accumulate the incoming request body text
        StringBuilder jsonBody = new StringBuilder();

        // Open the request reader with try-with-resources so it closes automatically
        try (BufferedReader reader = req.getReader()) {

            // Hold each line read from the request body
            String line;

            // Read and append every line until end of stream
            while ((line = reader.readLine()) != null) {
                jsonBody.append(line);
            }
        }

        // Display the received JSON in Tomcat's console
        System.out.println("Received JSON:");
        System.out.println(jsonBody);

        // Configure JSON response content type and HTTP 200 OK status
        res.setContentType("application/json;charset=UTF-8");
        res.setStatus(HttpServletResponse.SC_OK);

        // Obtain writer to send the JSON response body
        PrintWriter out = res.getWriter();

        // Send a JSON confirmation payload back to the client
        out.println(
    "{"
    + "\"status\": \"success\","
    + "\"message\": \"Student JSON received successfully\""
    + "}"
);
    }
}

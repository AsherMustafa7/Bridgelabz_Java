package com.asher.servlet;

/*
Write a servlet program that deserializes incoming JSON into a Student_9 object using Jackson and handles malformed JSON input by returning an HTTP 400 Bad Request error response.

Hint =>
1. Map the servlet to the "/student-error" URL pattern using @WebServlet.
2. Override doPost and configure UTF-8 character encoding and JSON response content type.
3. Create an ObjectMapper instance and obtain the request BufferedReader and response PrintWriter.
4. Deserialize the request JSON into a Student_9 object, set HTTP 200 OK, and serialize it back to the response.
5. Catch JsonProcessingException, set HTTP 400 status, and send an error message to the client.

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

import com.fasterxml.jackson.core.JsonProcessingException;


// Map this servlet to the /student-error URL endpoint
@WebServlet("/student-error")
// Servlet class that parses student JSON and handles JSON parsing errors
public class StudentJsonErrorServlet_12 extends HttpServlet
{
    // Handle HTTP POST requests carrying a JSON student payload
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        // Set request character encoding to UTF-8
        req.setCharacterEncoding("UTF-8");
        // Set response content type to JSON and encoding to UTF-8
        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
        // Create Jackson ObjectMapper for JSON serialization and deserialization
        ObjectMapper mp = new ObjectMapper();
        // Get reader to read incoming request body
        BufferedReader br= req.getReader();
        // Get writer to send response output
        PrintWriter out = res.getWriter();
        try
        {
            
            // Deserialize the JSON request body into a Student_9 object
            Student_9 s = mp.readValue(br,Student_9.class);
            // Set HTTP status to 200 OK
            res.setStatus(HttpServletResponse.SC_OK);
            // Serialize the Student_9 object back as JSON to the response
            mp.writeValue(out, s);
        }
        catch(JsonProcessingException e)
        {
            // Set HTTP status to 400 Bad Request for invalid JSON input
            res.setStatus(400);
            // Write JSON error responses using println and write
            out.println("WEll this is the out.println wala: {\"error\":\"Invalid JSON format\",\"message\":\"Please send valid JSON.\"}");
            out.write("WEll this is the out.write wala: {\"error\":\"Invalid JSON format\",\"message\":\"Please send valid JSON.\"}");

        }
    }
}

package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Simple Servlet class to demonstrate a successful build and deployment.
 * Mapped to the root context "/hello".
 */
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles the HTTP GET request.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set content type of the response
        response.setContentType("text/html");
        
        // Actual logic goes here
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Maven Servlet Build</title></head>");
        out.println("<body>");
        out.println("<h1>Hello from the Maven Built Web App!</h1>");
        out.println("<p>Artifact ID: cicd-web-app</p>");
        out.println("<p>Version: 1.0-SNAPSHOT</p>");
        out.println("<p>Deployment Name: hello-app.war</p>");
        out.println("</body>");
        out.println("</html>");
    }
}


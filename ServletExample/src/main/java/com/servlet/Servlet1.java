package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class Servlet1 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");

        PrintWriter out = resp.getWriter();
        out.println("<h2>Hi " + username + " From Servlet1</h2>");

        // Calling Servlet2
        RequestDispatcher rd = req.getRequestDispatcher("callingServlet2");
        rd.include(req, resp);
    }
}
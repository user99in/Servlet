package com.app;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;
import java.sql.*;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    // ─────────────────────────────────────────────────
    // POST — Insert new employee into DB
    // ─────────────────────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String empName  = request.getParameter("empName").trim();
        String salaryStr = request.getParameter("salary").trim();

         if (empName.isEmpty() || salaryStr.isEmpty()) {
            response.sendRedirect("index.html");
            return;
        }

        double salary = Double.parseDouble(salaryStr);

         String sql = "INSERT INTO employee (emp_name, salary) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, empName);
            ps.setDouble(2, salary);
            ps.executeUpdate();

            System.out.println("Inserted: " + empName);

        } catch (SQLException e) {
            e.printStackTrace();
        }

         response.sendRedirect("EmployeeServlet");
    }

       @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html><html>");
        out.println("<head><title>All Employees</title>");
        out.println("<style>");
        out.println("  body { font-family: Arial, sans-serif; padding: 30px; }");
        out.println("  table { border-collapse: collapse; width: 60%; }");
        out.println("  th { background: #2196F3; color: white; padding: 10px; }");
        out.println("  td { padding: 8px 12px; border: 1px solid #ddd; }");
        out.println("  tr:nth-child(even) { background: #f2f2f2; }");
        out.println("  .total { font-weight: bold; background: #e8f5e9; }");
        out.println("  a { display:inline-block; margin-top:16px; color:#2196F3; }");
        out.println("</style></head><body>");

        out.println("<h2>Employee List</h2>");
        out.println("<table>");
        out.println("  <tr>");
        out.println("    <th>ID</th>");
        out.println("    <th>Employee Name</th>");
        out.println("    <th>Monthly Salary (₹)</th>");
        out.println("    <th>Annual Salary (₹)</th>");
        out.println("  </tr>");

         String sql = "SELECT * FROM employee ORDER BY id DESC";
        double totalMonthly = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int    id      = rs.getInt("id");
                String name    = rs.getString("emp_name");
                double monthly = rs.getDouble("salary");
                double annual  = monthly * 12;

                totalMonthly += monthly;

                out.println("  <tr>");
                out.println("    <td>" + id + "</td>");
                out.println("    <td>" + name + "</td>");
                out.printf ("    <td>₹%.2f</td>%n", monthly);
                out.printf ("    <td>₹%.2f</td>%n", annual);
                out.println("  </tr>");
            }

        } catch (SQLException e) {
            out.println("<tr><td colspan='4'>DB Error: " + e.getMessage() + "</td></tr>");
            e.printStackTrace();
        }

         out.printf("<tr class='total'><td colspan='2'>Total</td><td>₹%.2f</td><td>₹%.2f</td></tr>%n",
                   totalMonthly, totalMonthly * 12);

        out.println("</table>");
        out.println("<a href='index.html'>+ Add Another Employee</a>");
        out.println("</body></html>");
    }
}
package com.app;

public class ViewServlet {

}
import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/view")
public class ViewServlet extends HttpServlet {

    Connection cn;

    public void init(ServletConfig config) throws ServletException {
        cn = (Connection) config.getServletContext().getAttribute("CONN");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM visual_data");
            ResultSet rs = ps.executeQuery();

            out.println("<h2>Stored Images</h2>");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");

                out.println("<p>" + name + "</p>");
                out.println("<img src='image?id=" + id + "' width='200'/><br><br>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package com.app;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class DisplayImageServlet extends HttpServlet {

    Connection cn;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        cn = (Connection) config.getServletContext().getAttribute("CONN");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            PreparedStatement ps = cn.prepareStatement(
                    "SELECT image FROM visual_data WHERE id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                byte[] imgData = rs.getBytes("image");

                resp.setContentType("image/jpeg"); // or image/png
                OutputStream os = resp.getOutputStream();
                os.write(imgData);
                os.flush();
                os.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
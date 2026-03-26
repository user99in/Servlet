package com.app;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.*;
import jakarta.servlet.http.Part;

@MultipartConfig
public class ImageServlet extends HttpServlet {

    Connection cn;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        cn = (Connection) config.getServletContext().getAttribute("CONN");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            String name = req.getParameter("txt_name");

            Part filePart = req.getPart("file_upload");
            InputStream inputStream = filePart.getInputStream();

            PreparedStatement ps = cn.prepareStatement(
                    "INSERT INTO visual_data(name, image) VALUES (?, ?)");

            ps.setString(1, name);
            ps.setBlob(2, inputStream);

            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("Image Uploaded Successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
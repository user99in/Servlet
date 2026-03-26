import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

import jakarta.servlet.annotation.MultipartConfig;

import javax.servlet.annotation.*;

@WebServlet("/image")
@MultipartConfig(maxSize = 100000)
public class ImageDisplayServlet extends HttpServlet {

    Connection cn;

    public void init(ServletConfig config) throws ServletException {
        cn = (Connection) config.getServletContext().getAttribute("CONN");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            PreparedStatement ps = cn.prepareStatement(
                "SELECT image FROM visual_data WHERE id=?"
            );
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
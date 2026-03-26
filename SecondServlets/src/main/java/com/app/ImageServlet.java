import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/upload")
@MultipartConfig
public class ImageServlet extends HttpServlet {

    Connection cn;

    public void init(ServletConfig config) throws ServletException {
        cn = (Connection) config.getServletContext().getAttribute("CONN");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        try {
            String name = req.getParameter("txt_name");
            Part filePart = req.getPart("file_upload");

            InputStream inputStream = filePart.getInputStream();

            PreparedStatement ps = cn.prepareStatement(
                "INSERT INTO visual_data(name,image) VALUES (?,?)"
            );

            ps.setString(1, name);
            ps.setBlob(2, inputStream);

            int row = ps.executeUpdate();

            if (row > 0) {
                resp.getWriter().println("Image Uploaded Successfully!<br>");
                resp.getWriter().println("<a href='upload.jsp'>Upload Another</a><br>");
                resp.getWriter().println("<a href='view'>View Images</a>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Error: " + e.getMessage());
        }
    }
}
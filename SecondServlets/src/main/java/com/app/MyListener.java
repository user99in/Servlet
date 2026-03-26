import java.sql.Connection;
import java.sql.DriverManager;
import javax.servlet.*;

public class MyListener implements ServletContextListener {

    public void contextInitialized(ServletContextEvent event) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/empdb",
                "root",
                "boot"
            );

            event.getServletContext().setAttribute("CONN", cn);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void contextDestroyed(ServletContextEvent event) {
    }
}
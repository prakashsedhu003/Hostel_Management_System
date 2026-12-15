
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kce.wad.model.User;
import in.kce.wad.dao.UserDAO;

@WebServlet("/SignupServlet")

public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        try {

            User u = new User();

            u.setUsername(username);
            u.setPassword(password);
            u.setEmail(email);

            UserDAO dao = new UserDAO();

            boolean result = dao.register(u);

            if (result) {
                out.println("<h2>Sign-up successful!</h2>");
                out.println("<a href='index.html'>Login Now</a>");
            }
            else {
                out.println("<h2>Username already exists!</h2>");
                out.println("<a href='signup.html'>Try Again</a>");
            }

        }
        catch (SQLException e) {

            out.println("<h3>Database error occurred.</h3>");
            e.printStackTrace();
        }

        out.println("<br><hr>");
        out.println("<center>");
        
        out.println("<br>Hostel Management System");
        out.println("</center>");

        out.println("</body></html>");
    }
}

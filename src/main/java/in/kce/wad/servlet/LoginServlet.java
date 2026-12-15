
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        PrintWriter out = response.getWriter();

        try {

            UserDAO dao = new UserDAO();

            boolean result = dao.login(username, password);

            if (result) {

                // Create session after successful login
                HttpSession session = request.getSession();

                session.setAttribute("username", username);

                // Redirect to welcome page
                response.sendRedirect("WelcomeServlet");
            }
            else {

                // Show error above login form
                showLoginForm(out,
                    "Invalid username or password!");
            }

        }
        catch (SQLException e) {

            showLoginForm(out, "Database connection error.");
            e.printStackTrace();
        }
    }

    private void showLoginForm(PrintWriter out, String error) {

        out.println("<html><body>");

        out.println("<h2 align='center'>Hostel Resident Login</h2>");

        out.println("<p style='color:red;text-align:center;'>"
                + error + "</p>");

        out.println("<form action='LoginServlet' method='post'>");

        out.println("Username: ");
        out.println("<input type='text' name='username' required>");
        out.println("<br><br>");

        out.println("Password: ");
        out.println("<input type='password' name='password' required>");
        out.println("<br><br>");

        out.println("<input type='submit' value='Login'>");

        out.println("</form>");

        out.println("<center>");
        out.println("<a href='signup.html'>Create Account</a>");
        out.println("</center>");

        out.println("<br><hr>");
        out.println("<center>");
        out.println("<br>Hostel Management System");
        out.println("</center>");

        out.println("</body></html>");
    }
}

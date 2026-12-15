
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")

public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Check existing session
        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("username") == null) {

            response.sendRedirect("index.html");
            return;
        }

        String username =
                (String) session.getAttribute("username");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h2 align='center'>Hostel Management Dashboard</h2>");

        out.println("<h3>Welcome, " + escape(username) + "!</h3>");

        out.println("<h3 align='center'>Registered Hostel Residents</h3>");

        try {

            UserDAO dao = new UserDAO();

            List<User> users = dao.getAllUsers();

            out.println("<table border='1' cellpadding='10' align='center'>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Username</th>");
            out.println("<th>Email</th>");
            out.println("</tr>");

            for (User u : users) {

                out.println("<tr>");

                out.println("<td>" + u.getId() + "</td>");

                out.println("<td>" +
                        escape(u.getUsername()) + "</td>");

                out.println("<td>" +
                        escape(u.getEmail()) + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");

        }
        catch (SQLException e) {

            out.println("<p>Unable to retrieve resident details.</p>");
            e.printStackTrace();
        }

        // Logout link
        out.println("<br><center>");
        out.println("<a href='index.html'>Logout</a>");
        out.println("</center>");

        out.println("<br><hr>");

        out.println("<center>");
        out.println("<br>Hostel Management System");
        out.println("</center>");

        out.println("</body></html>");
    }

    // HTML escaping for displayed user data
    private String escape(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    // Handle logout
    protected void doGetLogout(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.sendRedirect("index.html");
        
        }
    }


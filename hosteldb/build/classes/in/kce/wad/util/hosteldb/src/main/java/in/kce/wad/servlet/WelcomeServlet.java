
package in.kce.wad.servlet;

import java.io.*;
import java.util.List;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        UserDAO dao = new UserDAO();

        List<User> users;

        try {
            users = dao.getAllUsers();
        } catch (java.sql.SQLException e) {
            throw new ServletException(e);
        }

        out.println("<html><body>");
        out.println("<h2>Welcome!</h2>");
        out.println("<h3>Hostel Users</h3>");

        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Username</th><th>Email</th></tr>");

        for (User u : users) {
            out.println("<tr>");
            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("<p>Server Time: " + new java.util.Date() + "</p>");
        out.println("<a href='LogoutServlet'>Logout</a>");
        out.println("</body></html>");
    }
}

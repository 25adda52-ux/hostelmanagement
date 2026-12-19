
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
import in.kce.wad.util.PageUtil;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        if ("1".equals(request.getParameter("logout"))) {

            HttpSession session = request.getSession(false);

            if (session != null) {
                session.invalidate();
            }
        }

        response.sendRedirect(
            request.getContextPath() + "/login.html"
        );
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        try {

            boolean result = dao.login(username, password);

            if (result) {

                HttpSession session = request.getSession();

                session.setAttribute("username", username);

                response.sendRedirect(
                    request.getContextPath() + "/WelcomeServlet"
                );

            } else {

                showLoginForm(response, request,
                    "Invalid username or password. Please try again.");
            }

        } catch (SQLException e) {

            e.printStackTrace();

            showLoginForm(response, request,
                "Database connection error.");
        }
    }

    private void showLoginForm(HttpServletResponse response,
            HttpServletRequest request, String error)
            throws IOException {

        PrintWriter out = response.getWriter();

        String context = request.getContextPath();

        out.println("<html><body>");

        out.println("<h2>Hostel Login</h2>");

        out.println("<p style='color:red'>"
                + PageUtil.escape(error) + "</p>");

        out.println("<form action='" + context
                + "/LoginServlet' method='post'>");

        out.println("Username: <input type='text' "
                + "name='username' required><br><br>");

        out.println("Password: <input type='password' "
                + "name='password' required><br><br>");

        out.println("<input type='submit' value='Login'>");

        out.println("</form>");

        out.println("<a href='" + context
                + "/signup.html'>Sign up</a>");

        PageUtil.printFooter(out);

        out.println("</body></html>");
    }
}

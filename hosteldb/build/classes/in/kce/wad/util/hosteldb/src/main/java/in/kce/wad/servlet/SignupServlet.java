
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
import in.kce.wad.util.PageUtil;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Hostel Sign-up Result</h2>");

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()
                || email == null || email.trim().isEmpty()) {

            out.println("<p>Please fill in all fields.</p>");

        } else {

            User u = new User(
                username.trim(), password, email.trim()
            );

            UserDAO dao = new UserDAO();

            try {

                boolean result = dao.register(u);

                if (result) {

                    out.println("<h3>Sign-up successful!</h3>");
                    out.println("<p>Your account has been created.</p>");
                    out.println("<a href='login.html'>Login Now</a>");

                } else {

                    out.println("<h3>Username already exists.</h3>");
                    out.println("<a href='signup.html'>Try Again</a>");
                }

            } catch (SQLException e) {

                e.printStackTrace();
                out.println("<p>Database error. Please try again.</p>");
            }
        }

        out.println("<br><a href='signup.html'>Back to Sign-up</a>");

        PageUtil.printFooter(out);

        out.println("</body></html>");
    }
}

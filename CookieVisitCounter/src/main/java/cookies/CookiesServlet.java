package cookies;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.net.URLDecoder;
@WebServlet("/CookieServlet")
public class CookiesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();

        String username = null;
        int count = 0;

        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("username")) {
                	username = URLDecoder.decode(c.getValue(), "UTF-8");
                }
                if (c.getName().equals("count")) {
                    count = Integer.parseInt(c.getValue());
                }
            }
        }

        if (username == null) {
            out.println("<h2>Enter Your Name</h2>");
            out.println("<form action='CookieServlet' method='post'>");
            out.println("Name: <input type='text' name='username' required>");
            out.println("<input type='submit' value='Save'>");
            out.println("</form>");
        } else {
            count++;

            Cookie c = new Cookie("count", String.valueOf(count));
            c.setMaxAge(60 * 60 * 24 * 30);
            response.addCookie(c);

            out.println("<h2>Welcome  SATHAIYA R !</h2>");
            out.println("<h3>Visit Count: " + count + "</h3>");
        }

        out.println("<hr>");
        out.println("<footer>Register Number: YOUR REGISTER NUMBER:721225adda52</footer>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");

        Cookie c = new Cookie("username",
                URLEncoder.encode(username, "UTF-8"));
        c.setMaxAge(60 * 60 * 24 * 30);
        response.addCookie(c);

        response.sendRedirect("CookieServlet");
    }
}
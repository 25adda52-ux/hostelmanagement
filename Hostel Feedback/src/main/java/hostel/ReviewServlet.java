package hostel;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ReviewServlet")
public class ReviewServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null) {
            out.println("<h2>Session expired - start again</h2>");
            return;
        }

        String name = (String) session.getAttribute("name");
        String regno = (String) session.getAttribute("regno");
        String room = (String) session.getAttribute("room");

        String clean = request.getParameter("cleanliness");
        String food = request.getParameter("food");
        String warden = request.getParameter("warden");

        out.println("<h2>Hostel Feedback Details</h2>");
        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Name</td><td>"+name+"</td></tr>");
        out.println("<tr><td>Register Number</td><td>"+regno+"</td></tr>");
        out.println("<tr><td>Room Number</td><td>"+room+"</td></tr>");
        out.println("<tr><td>Room Cleanliness</td><td>"+clean+"</td></tr>");
        out.println("<tr><td>Food Quality</td><td>"+food+"</td></tr>");
        out.println("<tr><td>Warden Service</td><td>"+warden+"</td></tr>");

        out.println("</table>");

        out.println("<p>Session ID: "+session.getId()+"</p>");
        out.println("<p>Register Number: "+regno+"</p>");
        out.println("<a href='LogoutServlet'>Logout</a>");
    }
}
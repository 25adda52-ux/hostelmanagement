package hostel;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Step1Servlet")
public class Step1Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();

        String name = request.getParameter("name");
        String regno = request.getParameter("regno");
        String room = request.getParameter("room");

        session.setAttribute("name", name);
        session.setAttribute("regno", regno);
        session.setAttribute("room", room);

        out.println("<h2>Hostel Resident Details Saved!</h2>");
        out.println("<p>Welcome " + name + "</p>");
        out.println("<a href='rate.html'>Next</a>");
    }
}
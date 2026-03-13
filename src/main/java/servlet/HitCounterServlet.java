package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/counter")
public class HitCounterServlet extends HttpServlet {
    private CounterDAO dao = new CounterDAO();

    // Handle Login
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String name = request.getParameter("username");
        int userId = dao.loginUser(name);
        
        HttpSession session = request.getSession();
        session.setAttribute("userId", userId);
        session.setAttribute("userName", name);
        session.setAttribute("sessionCount", 0);
        
        response.sendRedirect("counter"); // Redirect to the GET method below
    }

    // Handle Clicks
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Increment DB
        dao.incrementHits(userId);

        // Increment Local Session
        Integer sCount = (Integer) session.getAttribute("sessionCount");
        sCount++;
        session.setAttribute("sessionCount", sCount);

        // Prepare Data for JSP
        request.setAttribute("totalHits", dao.getTotalWorldHits());
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
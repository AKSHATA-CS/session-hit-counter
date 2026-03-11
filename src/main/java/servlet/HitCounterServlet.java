package servlet;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/counter")
public class HitCounterServlet extends HttpServlet {
    private CounterDAO dao = new CounterDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // --- SESSION LOGIC ---
        HttpSession session = request.getSession();
        Integer sessionCount = (Integer) session.getAttribute("sessionCount");
        sessionCount = (sessionCount == null) ? 1 : sessionCount + 1;
        session.setAttribute("sessionCount", sessionCount);

        // --- DATABASE LOGIC (JDBC) ---
        int totalHits = dao.incrementAndGetTotal();

        // --- PASS TO JSP ---
        request.setAttribute("totalHits", totalHits);
        
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
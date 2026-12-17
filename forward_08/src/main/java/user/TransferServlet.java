package user;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TransferServlet")
public class TransferServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String contextPath = request.getContextPath();

        if ("jsp_forward".equals(action)) {
            RequestDispatcher rd = request.getRequestDispatcher("/user/result.jsp");
            rd.forward(request, response);
        } else if ("jsp_redirect".equals(action)) {
            response.sendRedirect(contextPath + "/user/result.jsp");
        } else if ("servlet_forward".equals(action)) {
            RequestDispatcher rd = request.getRequestDispatcher("/UserAddServlet");
            rd.forward(request, response);
        } else if ("servlet_redirect".equals(action)) {
            response.sendRedirect(contextPath + "/UserAddServlet");
        }
    }
}
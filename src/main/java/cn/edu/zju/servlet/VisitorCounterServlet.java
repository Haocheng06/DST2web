package cn.edu.zju.servlet;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/counter")
public class VisitorCounterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext context = getServletContext();

        Integer count = (Integer) context.getAttribute("visitorCount");
        if (count == null) {
            count = 0;
        }

        count = count + 1;
        context.setAttribute("visitorCount", count);

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Visitor Counter</title></head>");
        out.println("<body>");
        out.println("<h1>Visitor Counter</h1>");
        out.println("<p>Current count: " + count + "</p>");
        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}
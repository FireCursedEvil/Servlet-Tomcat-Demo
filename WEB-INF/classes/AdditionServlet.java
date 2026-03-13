import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AdditionServlet extends HttpServlet
{

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
                      throws ServletException, IOException
    {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int a = Integer.parseInt(request.getParameter("num1"));
        int b = Integer.parseInt(request.getParameter("num2"));

        int sum = a + b;

        out.println("<h2>Result = " + sum + "</h2>");

    }

}
package servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get parameters from the form
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Set response content type
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            // Check if password length is less than 8 characters
            if (password != null && password.length() < 8) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Login Result</title>");
                out.println("<style>");
                out.println("body { font-family: Arial, sans-serif; margin: 50px; }");
                out.println(".weak-password { color: red; font-weight: bold; }");
                out.println("</style>");
                out.println("</head>");
                out.println("<body>");
                out.println("<div class='weak-password'>");
                out.println("Hello " + username + ", your password is weak. Try a strong one.");
                out.println("</div>");
                out.println("<br><a href='assignment1.html'>Go Back</a>");
                out.println("</body>");
                out.println("</html>");
            } else {
                // Password is strong (8+ characters)
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Login Result</title>");
                out.println("<style>");
                out.println("body { font-family: Arial, sans-serif; margin: 50px; }");
                out.println(".welcome { color: green; font-weight: bold; font-size: 24px; }");
                out.println("</style>");
                out.println("</head>");
                out.println("<body>");
                out.println("<div class='welcome'>");
                out.println("Welcome " + username);
                out.println("</div>");
                out.println("<br><a href='assignment1.html'>Go Back</a>");
                out.println("</body>");
                out.println("</html>");
            }
        } finally {
            out.close();
        }
    }
}

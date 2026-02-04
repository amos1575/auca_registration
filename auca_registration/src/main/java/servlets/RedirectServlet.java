package servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;

@WebServlet("/RedirectServlet")
public class RedirectServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get the search query from the input field
        String query = request.getParameter("query");
        
        if (query != null && !query.trim().isEmpty()) {
            // Encode the query for URL
            String encodedQuery = URLEncoder.encode(query, "UTF-8");
            
            // Redirect to Google with the search query
            String googleUrl = "https://www.google.com/search?q=" + encodedQuery;
            response.sendRedirect(googleUrl);
        } else {
            // If no query provided, redirect to Google home page
            response.sendRedirect("https://www.google.com");
        }
    }
}

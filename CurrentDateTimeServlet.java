package exercises;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/date-time")
public class CurrentDateTimeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><title>Result</title><link rel='stylesheet' href='style.css'></head><body><main>");
        try {
            java.time.ZonedDateTime now = java.time.ZonedDateTime.now(java.time.ZoneId.of("Asia/Kolkata"));
            out.println("<p>" + now.format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss z")) + "</p>");
        } catch (NumberFormatException e) {
            out.println("<p>Please enter valid numbers.</p>");
        } catch (IllegalArgumentException e) {
            out.println("<p>" + escape(e.getMessage()) + "</p>");
        }
        out.println("<p><a href='date-time.html'>Back to exercise</a> | <a href='index.html'>Home</a></p></main></body></html>");
    }

    // Escape user input before displaying it in HTML.
    private static String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;")
                    .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}

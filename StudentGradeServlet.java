package exercises;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/grade")
public class StudentGradeServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><title>Result</title><link rel='stylesheet' href='style.css'></head><body><main>");
        try {
            int m1 = Integer.parseInt(request.getParameter("m1"));
            int m2 = Integer.parseInt(request.getParameter("m2"));
            int m3 = Integer.parseInt(request.getParameter("m3"));
            if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100)
                throw new IllegalArgumentException("Marks must be between 0 and 100.");
            int total = m1 + m2 + m3;
            double average = total / 3.0;
            String grade;
            if (average >= 90) grade = "A";
            else if (average >= 75) grade = "B";
            else if (average >= 60) grade = "C";
            else if (average >= 40) grade = "D";
            else grade = "F";
            out.println("<p>Total: " + total + " / 300</p>");
            out.printf(java.util.Locale.ROOT, "<p>Average: %.2f</p>%n", average);
            out.println("<p>Grade: " + grade + "</p>");
        } catch (NumberFormatException e) {
            out.println("<p>Please enter valid numbers.</p>");
        } catch (IllegalArgumentException e) {
            out.println("<p>" + escape(e.getMessage()) + "</p>");
        }
        out.println("<p><a href='grade.html'>Back to exercise</a> | <a href='index.html'>Home</a></p></main></body></html>");
    }

    // Escape user input before displaying it in HTML.
    private static String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;")
                    .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}

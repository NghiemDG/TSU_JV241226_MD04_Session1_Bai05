package webapp.md4_session01_ex05;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "login", value = "/login")
public class LoginServlet extends HttpServlet {
    private static String username = "NguyenVanA";
    private static String password = "matkhauco8kytu";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String nameInput = req.getParameter("username");
        String passwordInput = req.getParameter("password");
        String error = "Invalid username or password";
        if (nameInput == null || passwordInput == null || !nameInput.equals(username) || !passwordInput.equals(password)) {
            req.setAttribute("error", error);
            req.getRequestDispatcher("index.jsp").forward(req, resp);
        } else{
           resp.sendRedirect("home.jsp");
        }
    }
}

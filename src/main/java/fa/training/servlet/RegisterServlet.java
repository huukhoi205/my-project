package fa.training.servlet;

import fa.training.dao.UserDao;
import fa.training.entities.User;
import fa.training.utils.Constants;
import fa.training.utils.LogFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.regex.Pattern;


public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.compile(regex).matcher(email).matches();
    }

    private boolean validateForm(HttpServletRequest request) {
        String firstName = request.getParameter("firstName");
        String lastName  = request.getParameter("lastName");
        String email     = request.getParameter("email");
        String userName  = request.getParameter("userName");
        String password  = request.getParameter("password");
        String confirm   = request.getParameter("confirmPassword");

        if (firstName == null || lastName == null || email == null ||
            userName == null || password == null || confirm == null ||
            firstName.trim().isEmpty() || lastName.trim().isEmpty() ||
            email.trim().isEmpty() || userName.trim().isEmpty() ||
            password.trim().isEmpty() || confirm.trim().isEmpty()) {
            request.setAttribute("message", "Please fill all mandatory fields.");
            return false;
        }

        if (!isValidEmail(email)) {
            request.setAttribute("message", "Email is incorrect format.");
            return false;
        }

        if (!password.equals(confirm)) {
            request.setAttribute("message", "Confirm password does not match.");
            return false;
        }

        return true;
    }

    private void loadUserList(HttpServletRequest request) {
        try {
            List<User> userList = new UserDao().getAllUsers();
            request.setAttribute("userList", userList);
        } catch (Exception e) {
            request.setAttribute("message", "Error loading user list: " + e.getMessage());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        loadUserList(request);
        request.getRequestDispatcher("/views/register-user.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        if (!validateForm(request)) {
            loadUserList(request);
            request.getRequestDispatcher("/views/register-user.jsp").forward(request, response);
            return;
        }

        User user = new User(
                request.getParameter("firstName"),
                request.getParameter("lastName"),
                request.getParameter("email"),
                request.getParameter("userName"),
                request.getParameter("password")
        );
        try {
            boolean success = new UserDao().registerUser(user);
            if (success) {
                request.setAttribute("message", "User registered successfully!");
            } else {
                request.setAttribute("message", Constants.REGISTER_FAIL_MESSAGE);
            }
        } catch (ClassNotFoundException | SQLException e) {
            LogFactory.getLogger().error("Error registering user", e);
            request.setAttribute("message", "Error registering user: " + e.getMessage());
        }

        loadUserList(request);
        request.getRequestDispatcher("/views/register-user.jsp").forward(request, response);
    }
}

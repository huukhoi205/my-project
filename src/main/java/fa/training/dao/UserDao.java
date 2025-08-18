package fa.training.dao;

import fa.training.entities.User;
import fa.training.utils.DBUtils;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class UserDao {

    public boolean registerUser(User user) throws ClassNotFoundException, IOException, SQLException {
        try (Connection connection = DBUtils.getConnection();
             CallableStatement stmt = connection.prepareCall("{call usp_registerUser(?,?,?,?,?)}")) {

            stmt.setString(1, user.getFirstName());
            stmt.setString(2, user.getLastName());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getUserName());
            stmt.setString(5, user.getPassword());

            return stmt.executeUpdate() > 0;
        }
    }

    public List<User> getAllUsers() throws SQLException, ClassNotFoundException {
        List<User> userList = new ArrayList<>();
        try (Connection connection = DBUtils.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT first_name, last_name, email, user_name, password FROM users")) {

            while (rs.next()) {
                User user = new User(
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("user_name"),
                        rs.getString("password")
                );
                userList.add(user);
            }
        }
        return userList;
    }
}

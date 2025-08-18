<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="fa.training.entities.User" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register User</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>resources/css/register-user.css">
</head>
<body>
    <h2>User Detail</h2>
    <div class="error" id="error">${message}</div>
    <form action="<%=request.getContextPath()%>/register" method="post" onsubmit="return validateRegister()" name="frm-register">
        <label>First Name *:</label><input type="text" id="firstName" name="firstName"><br>
        <label>Last Name *:</label><input type="text" id="lastName" name="lastName"><br>
        <label>Email *:</label><input type="text" id="email" name="email"><br>
        <label>User Name *:</label><input type="text" id="userName" name="userName"><br>
        <label>Password *:</label><input type="password" id="password" name="password"><br>
        <label>Confirm Password *:</label><input type="password" id="confirmPassword" name="confirmPassword"><br>
        <input type="submit" value="Register">
    </form>
    <div>User List</div>
    <table id="tbl-result">
        <thead>
            <tr>
                <th>No</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Email</th>
                <th>Username</th>
            </tr>
        </thead>
        <tbody>
            <% 
                List<User> userList = (List<User>) request.getAttribute("userList");
                if (userList != null) {
                    for (int i = 0; i < userList.size(); i++) {
                        User user = userList.get(i);
            %>
            <tr>
                <td><%= i + 1 %></td>
                <td><%= user.getFirstName() %></td>
                <td><%= user.getLastName() %></td>
                <td><%= user.getEmail() %></td>
                <td><%= user.getUserName() %></td>
            </tr>
            <% 
                    }
                }
            %>
        </tbody>
    </table>
    <script src="<%=request.getContextPath()%>resources/js/register-user.js"></script>
</body>
</html>
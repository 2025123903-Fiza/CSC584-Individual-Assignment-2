<%-- 
    Document   : viewProfiles
    Created on : Dec 4, 2026, 11:40:37 PM
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, ProfileBean.ProfileBean"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Student Profiles</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="container-wide">
        <h2>Registered Student Profiles</h2>

        <form action="ProfileServlet" method="GET" class="search-form">
            <input type="text" name="keyword" placeholder="Search by Student ID or Name..." 
                   value="<%= request.getAttribute("keyword") != null ? request.getAttribute("keyword") : "" %>">
            <button type="submit" class="btn search-btn">Search</button>
            <a href="ProfileServlet" class="btn btn-reset">Reset</a>
        </form>

        <table>
            <thead>
                <tr>
                    <th>Student ID</th>
                    <th>Name</th>
                    <th>Programme</th>
                    <th>Email</th>
                    <th>Hobbies</th>
                    <th>Introduction</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<ProfileBean> profileList = (List<ProfileBean>) request.getAttribute("profileList");
                    if (profileList != null && !profileList.isEmpty()) {
                        for (ProfileBean p : profileList) {
                %>
                <tr>
                    <td><%= p.getStudentID() %></td>
                    <td><%= p.getName() %></td>
                    <td><%= p.getProgramme() %></td>
                    <td><%= p.getEmail() %></td>
                    <td><%= p.getHobbies() %></td>
                    <td><%= p.getIntroduction() %></td>
                    <td>
 
                        <a href="ProfileServlet?action=editForm&studentID=<%= p.getStudentID() %>" class="btn btn-edit">Edit</a>
                        <a href="ProfileServlet?action=delete&studentID=<%= p.getStudentID() %>" class="btn btn-delete" onclick="return confirm('Are you sure you want to delete this profile?');">Delete</a>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="7" class="text-center">No profile records found.</td>
                </tr>
                <% } %>
            </tbody>
        </table>
        
        <div class="text-center">
            <a href="index.html" class="btn btn-register">Register New Profile</a>
        </div>
    </div>
</body>
</html>
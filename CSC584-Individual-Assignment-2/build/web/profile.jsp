<%-- 
    Document   : profile
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Personal Profile</title>
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        
        <div class="profile-card">
            <h2>Submitted Personal Profile</h2>

            <p><strong>Name:</strong> ${profile.name}</p>
            <p><strong>Student ID:</strong> ${profile.studentID}</p>
            <p><strong>Programme:</strong> ${profile.programme}</p>
            <p><strong>Email:</strong> ${profile.email}</p>
            <p><strong>Hobbies:</strong> ${profile.hobbies}</p>
            <p><strong>Short Self-Introduction:</strong> ${profile.introduction}</p>

            <div class="button-group" style="margin-top: 20px;">
                <a href="index.html" class="btn btn-half btn-reset">Back to Form</a>
                <a href="ProfileServlet" class="btn btn-half btn-view-all">View All Profiles</a>
            </div>
        </div>

    </body>
</html>
<%-- 
    Document   : editProfile
    Created on : Dec 5, 2026, 1:17:42 AM
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit Student Profile</title>
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        <div class="container">
            <h2>Edit Student Profile</h2>
            
            <form action="ProfileServlet?action=update" method="POST">
                
                <div>
                    <label for="studentId">Student ID:</label>
                    <input type="text" id="studentId" name="studentId" value="${profile.studentID}" readonly style="background-color: #e9ecef; cursor: not-allowed;">
                </div>

                <div>
                    <label for="name">Name:</label>
                    <input type="text" id="name" name="name" value="${profile.name}" required>
                </div>

                <div>
                    <label for="programme">Programme:</label>
                    <input type="text" id="programme" name="programme" value="${profile.programme}" required>
                </div>

                <div>
                    <label for="email">Email:</label>
                    <input type="email" id="email" name="email" value="${profile.email}" required>
                </div>

                <div>
                    <label for="hobbies">Hobbies:</label>
                    <input type="text" id="hobbies" name="hobbies" value="${profile.hobbies}" required>
                </div>

                <div>
                    <label for="bio">Short Self-Introduction:</label>
                    <textarea id="bio" name="bio" rows="4" cols="40" required>${profile.introduction}</textarea>
                </div>

                <div class="button-group">
                    <input type="submit" value="Update" class="btn-half">
                    <a href="ProfileServlet" class="btn btn-half btn-reset" style="text-align: center;">Cancel</a>
                </div>

            </form>
        </div>
    </body>
</html>

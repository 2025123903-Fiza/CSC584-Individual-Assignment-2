/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import ProfileBean.ProfileBean;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author User
 */
@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {
    
    private static final String URL = "jdbc:derby://localhost:1527/StudentProfilesDB";
    private static final String USER = "app";
    private static final String PASSWORD = "app";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        String keyword = request.getParameter("keyword");
        
        String studentID = request.getParameter("studentId");
        String name = request.getParameter("name");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("bio");

        try {
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

                
                if ("delete".equals(action)) {
                    String targetID = request.getParameter("studentID");
                    String deleteSql = "DELETE FROM Profile WHERE studentID = ?";
                    try (PreparedStatement ps = conn.prepareStatement(deleteSql)) {
                        ps.setString(1, targetID);
                        ps.executeUpdate();
                    }
                    response.sendRedirect("ProfileServlet");
                    return;
                }

                if ("editForm".equals(action)) {
                    String targetID = request.getParameter("studentID");
                    String editSql = "SELECT * FROM Profile WHERE studentID = ?";
                    ProfileBean profile = null;

                    try (PreparedStatement ps = conn.prepareStatement(editSql)) {
                        ps.setString(1, targetID);
                        try (ResultSet rs = ps.executeQuery()) {
                            if (rs.next()) {
                                profile = new ProfileBean();
                                profile.setStudentID(rs.getString("studentID"));
                                profile.setName(rs.getString("name"));
                                profile.setProgramme(rs.getString("programme"));
                                profile.setEmail(rs.getString("email"));
                                profile.setHobbies(rs.getString("hobbies"));
                                profile.setIntroduction(rs.getString("introduction"));
                            }
                        }
                    }

                    request.setAttribute("profile", profile);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("editProfile.jsp");
                    dispatcher.forward(request, response);
                    return;
                }

                if ("update".equals(action)) {
                    String updateSql = "UPDATE Profile SET name = ?, programme = ?, email = ?, hobbies = ?, introduction = ? WHERE studentID = ?";
                    try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                        ps.setString(1, name);
                        ps.setString(2, programme);
                        ps.setString(3, email);
                        ps.setString(4, hobbies);
                        ps.setString(5, introduction);
                        ps.setString(6, studentID);
                        ps.executeUpdate();
                    }
                    response.sendRedirect("ProfileServlet");
                    return;
                }

                if (studentID != null && !studentID.isEmpty() && action == null) {
                    ProfileBean profile = new ProfileBean(studentID, name, programme, email, hobbies, introduction);
                    String insertSql = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) VALUES (?, ?, ?, ?, ?, ?)";

                    try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                        ps.setString(1, profile.getStudentID());
                        ps.setString(2, profile.getName());
                        ps.setString(3, profile.getProgramme());
                        ps.setString(4, profile.getEmail());
                        ps.setString(5, profile.getHobbies());
                        ps.setString(6, profile.getIntroduction());
                        ps.executeUpdate();
                    }

                    request.setAttribute("profile", profile);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("profile.jsp");
                    dispatcher.forward(request, response);
                    return;
                }

                List<ProfileBean> profileList = new ArrayList<>();
                String selectSql;
                boolean hasKeyword = (keyword != null && !keyword.trim().isEmpty());

                if (hasKeyword) {
                    selectSql = "SELECT * FROM Profile WHERE studentID LIKE ? OR name LIKE ?";
                } else {
                    selectSql = "SELECT * FROM Profile";
                }

                try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                    if (hasKeyword) {
                        String searchPattern = "%" + keyword.trim() + "%";
                        ps.setString(1, searchPattern);
                        ps.setString(2, searchPattern);
                    }

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            ProfileBean p = new ProfileBean();
                            p.setStudentID(rs.getString("studentID"));
                            p.setName(rs.getString("name"));
                            p.setProgramme(rs.getString("programme"));
                            p.setEmail(rs.getString("email"));
                            p.setHobbies(rs.getString("hobbies"));
                            p.setIntroduction(rs.getString("introduction"));
                            profileList.add(p);
                        }
                    }
                }

                request.setAttribute("profileList", profileList);
                request.setAttribute("keyword", keyword);
                RequestDispatcher dispatcher = request.getRequestDispatcher("viewProfiles.jsp");
                dispatcher.forward(request, response);

            }
        } catch (SQLException e) {
            throw new ServletException("Database Error: " + e.getMessage(), e);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

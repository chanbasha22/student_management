package controller;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.Student;

@WebServlet("/register")
public class Registration extends HttpServlet {

    private static final String DB_URL  = "jdbc:mysql://localhost:3306/col";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            /* ================= ADD ================= */
            if ("add".equals(action)) {

                String name = request.getParameter("name");
                String ageStr = request.getParameter("age");
                String gender = request.getParameter("gender");

                if (name != null && ageStr != null && gender != null &&
                    !name.isEmpty() && !ageStr.isEmpty() && !gender.isEmpty()) {

                    int age = Integer.parseInt(ageStr);

                    PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO students (name, age, gender) VALUES (?, ?, ?)");
                    ps.setString(1, name);
                    ps.setInt(2, age);
                    ps.setString(3, gender);
                    ps.executeUpdate();
                    ps.close();

                    conn.close();
                    response.sendRedirect("index.html?msg=added");
                } else {
                    conn.close();
                    response.sendRedirect("index.html?msg=invalid");
                }
            }

            /* ================= DELETE ================= */
            else if ("delete".equals(action)) {

                String name = request.getParameter("name");

                PreparedStatement ps = conn.prepareStatement(
                        "DELETE FROM students WHERE name=?");
                ps.setString(1, name);

                int rows = ps.executeUpdate(); // 🔥 key line
                ps.close();
                conn.close();

                if (rows > 0) {
                    response.sendRedirect("index.html?msg=deleted");
                } else {
                    response.sendRedirect("index.html?msg=notfound");
                }
            }

            /* ================= UPDATE ================= */
            else if ("update".equals(action)) {

                String name = request.getParameter("name");
                String ageStr = request.getParameter("age");
                String gender = request.getParameter("gender");

                if (name != null && ageStr != null && gender != null &&
                    !name.isEmpty() && !ageStr.isEmpty() && !gender.isEmpty()) {

                    int age = Integer.parseInt(ageStr);

                    PreparedStatement ps = conn.prepareStatement(
                        "UPDATE students SET age=?, gender=? WHERE name=?");
                    ps.setInt(1, age);
                    ps.setString(2, gender);
                    ps.setString(3, name);

                    int rows = ps.executeUpdate(); // 🔥 key line
                    ps.close();
                    conn.close();

                    if (rows > 0) {
                        response.sendRedirect("index.html?msg=updated");
                    } else {
                        response.sendRedirect("index.html?msg=notfound");
                    }
                } else {
                    conn.close();
                    response.sendRedirect("index.html?msg=invalid");
                }
            }

            /* ================= SHOW ================= */
            else if ("show".equals(action)) {

                List<Student> list = new ArrayList<>();

                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM students");

                while (rs.next()) {
                    Student s = new Student();
                    s.setName(rs.getString("name"));
                    s.setAge(rs.getInt("age"));
                    s.setGender(rs.getString("gender"));
                    list.add(s);
                }

                rs.close();
                st.close();
                conn.close();

                request.setAttribute("studentList", list);
                request.getRequestDispatcher("studentList.jsp")
                       .forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.html?msg=error");
        }
    }
}

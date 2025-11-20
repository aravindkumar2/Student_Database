package com.test;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class UpdateStudentServlet
 */
@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public UpdateStudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		int age = Integer.parseInt(request.getParameter("age"));
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String college = request.getParameter("college");
		String branch = request.getParameter("branch");

		final String URL = "jdbc:mysql://localhost:3306/mainproject?user=root&password=5684";
		String query = "UPDATE student SET name=?, age=?, email=?, phone=?, college=?, branch=? WHERE id=?";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL);
			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, email);
			ps.setString(4, phone);
			ps.setString(5, college);
			ps.setString(6, branch);
			ps.setInt(7, id);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				out.println("<h2 style='color:green;text-align:center;'>Student details updated successfully!</h2>");
			} else {
				out.println("<h2 style='color:red;text-align:center;'>Update failed! Student not found.</h2>");
			}
			out.println("<center><a href='Student.html'>Go Back</a></center>");

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			out.println("<h3 style='color:red;text-align:center;'>Error while updating data!</h3>");
		}
	}

}

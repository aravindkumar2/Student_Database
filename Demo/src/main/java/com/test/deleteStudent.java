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
 * Servlet implementation class deleteStudent
 */
@WebServlet("/deleteStudent")
public class deleteStudent extends GenericServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see GenericServlet#GenericServlet()
	 */
	public deleteStudent() {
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

		final String URL = "jdbc:mysql://localhost:3306/mainproject?user=root&password=5684";
		String query = "DELETE FROM student WHERE id = ?";

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(URL);

			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);

			int rowsDeleted = ps.executeUpdate();

			if (rowsDeleted > 0) {
				out.println("<h2 style='color:green;text-align:center;'>Student record deleted successfully!</h2>");
			} else {
				out.println("<h2 style='color:red;text-align:center;'>No student found with ID: " + id + "</h2>");
			}

			out.println("<center><a href='Student.html'>Go Back</a></center>");

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

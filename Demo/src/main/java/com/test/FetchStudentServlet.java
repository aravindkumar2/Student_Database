package com.test;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class FetchStudentServlet
 */
@WebServlet("/FetchStudentServlet")
public class FetchStudentServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see GenericServlet#GenericServlet()
	 */
	public FetchStudentServlet() {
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
		String query = "SELECT * FROM student WHERE id=?";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL);
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				out.println("<html><head><title>Update Student</title>");
				out.println("<style>");
				out.println("body { font-family: Poppins; background: #f7f7f7; }");
				out.println("div { width: 400px; margin: 50px auto; padding: 30px; border-radius: 10px; background: #fff; box-shadow: 0 0 10px rgba(0,0,0,0.2); }");
				out.println("h2 { text-align: center; color: #00cec9; margin-bottom: 20px; }");
				out.println("form { display: flex; flex-direction: column; }");
				out.println("label { margin-top: 10px; font-weight: 500; }");
				out.println("input[type='text'], input[type='number'], input[type='email'] { padding: 8px; border: 1px solid #ccc; border-radius: 5px; width: 100%; margin-top: 5px; }");
				out.println("input[type='submit'] { margin-top: 20px; background: #00cec9; color: white; border: none; padding: 10px; border-radius: 6px; cursor: pointer; font-weight: 500; }");
				out.println("input[type='submit']:hover { background: #009e9c; }");
				out.println("</style></head><body>");

				out.println("<div>");
				out.println("<h2>Update Student Details</h2>");
				out.println("<form action='UpdateStudentServlet' method='post'>");

				out.println("<input type='hidden' name='id' value='" + rs.getInt("id") + "'>");

				out.println("<label>Name:</label>");
				out.println("<input type='text' name='name' value='" + rs.getString("name") + "' required>");

				out.println("<label>Age:</label>");
				out.println("<input type='number' name='age' value='" + rs.getInt("age") + "' required>");

				out.println("<label>Email:</label>");
				out.println("<input type='email' name='email' value='" + rs.getString("email") + "' required>");

				out.println("<label>Phone:</label>");
				out.println("<input type='text' name='phone' value='" + rs.getString("phone") + "' required>");

				out.println("<label>College:</label>");
				out.println("<input type='text' name='college' value='" + rs.getString("college") + "' required>");

				out.println("<label>Branch:</label>");
				out.println("<input type='text' name='branch' value='" + rs.getString("branch") + "' required>");

				out.println("<input type='submit' value='Update Details'>");
				out.println("</form></div></body></html>");

			} else {
				out.println("<h2 style='color:red;text-align:center;'>No student found with ID: " + id + "</h2>");
				out.println("<center><a href='Student.html'>Go Back</a></center>");
			}
			out.println("<center><a href='Student.html'>Go Back</a></center>");


			rs.close();
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
			out.println("<h3 style='color:red;text-align:center;'>Error while fetching student data.</h3>");
		}
	}

}

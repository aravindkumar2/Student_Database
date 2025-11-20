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
 * Servlet implementation class viewStudent
 */
@WebServlet("/viewStudent")
public class viewStudent extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public viewStudent() {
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
	        final String QUERY = "SELECT * FROM student WHERE id = ?";

	        out.println("<!DOCTYPE html>");
	        out.println("<html lang='en'>");
	        out.println("<head>");
	        out.println("<meta charset='UTF-8'>");
	        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
	        out.println("<title>Student Details</title>");
	        out.println("<style>");
	        out.println("body {font-family: 'Poppins', sans-serif; background: linear-gradient(135deg, #55efc4, #00cec9); display: flex; justify-content: center; align-items: center; height: 100vh;}");
	        out.println(".container {background: white; padding: 30px 40px; border-radius: 15px; box-shadow: 0px 8px 20px rgba(0,0,0,0.2); width: 450px; text-align: center;}");
	        out.println("table {width: 100%; border-collapse: collapse; margin-top: 20px;}");
	        out.println("th, td {padding: 10px; text-align: left; border-bottom: 1px solid #ddd;}");
	        out.println("th {background-color: #00cec9; color: white;}");
	        out.println("tr:hover {background-color: #dfe6e9;}");
	        out.println("a {display: inline-block; margin-top: 20px; color: #00b894; text-decoration: none; font-weight: bold;}");
	        out.println("a:hover {color: #0984e3;}");
	        out.println("</style>");
	        out.println("</head>");
	        out.println("<body>");
	        out.println("<div class='container'>");
	        out.println("<h2>Student Details</h2>");

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(URL);
	            PreparedStatement ps = con.prepareStatement(QUERY);
	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                out.println("<table>");
	                out.println("<tr><th>ID</th><td>" + rs.getInt("id") + "</td></tr>");
	                out.println("<tr><th>Name</th><td>" + rs.getString("name") + "</td></tr>");
	                out.println("<tr><th>Age</th><td>" + rs.getInt("age") + "</td></tr>");
	                out.println("<tr><th>Email</th><td>" + rs.getString("email") + "</td></tr>");
	                out.println("<tr><th>Phone</th><td>" + rs.getString("phone") + "</td></tr>");
	                out.println("<tr><th>College</th><td>" + rs.getString("college") + "</td></tr>");
	                out.println("<tr><th>Branch</th><td>" + rs.getString("branch") + "</td></tr>");
	                out.println("</table>");
	            } else {
	                out.println("<h3 style='color:red;'>No student found with ID: " + id + "</h3>");
	            }

	            out.println("<a href='Student.html'>← Go Back</a>");

	            rs.close();
	            ps.close();
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	            out.println("<h3 style='color:red;'>Error retrieving student details!</h3>");
	        }

	        out.println("</div>");
	        out.println("</body>");
	        out.println("</html>");
	}

}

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
 * Servlet implementation class displayAllStudents
 */
@WebServlet("/displayAllStudents")
public class displayAllStudents extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public displayAllStudents() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		 response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        final String URL = "jdbc:mysql://localhost:3306/mainproject?user=root&password=5684";
	        final String QUERY = "SELECT * FROM student";

	        out.println("<!DOCTYPE html>");
	        out.println("<html lang='en'>");
	        out.println("<head>");
	        out.println("<meta charset='UTF-8'>");
	        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
	        out.println("<title>All Student Records</title>");
	        out.println("<style>");
	        out.println("body {font-family: 'Poppins', sans-serif; background: linear-gradient(135deg, #ffeaa7, #fdcb6e); display: flex; justify-content: center; align-items: center; min-height: 100vh;}");
	        out.println("table {border-collapse: collapse; width: 90%; max-width: 900px; background: white; border-radius: 15px; overflow: hidden; box-shadow: 0px 8px 20px rgba(0,0,0,0.2);}");
	        out.println("th, td {padding: 12px 15px; text-align: center; border-bottom: 1px solid #ddd;}");
	        out.println("th {background-color: #fdcb6e; font-weight: 600;}");
	        out.println("tr:hover {background-color: #f6e58d;}");
	        out.println("h2 {text-align: center; margin-bottom: 20px;}");
	        out.println("a {display: block; text-align: center; margin-top: 20px; color: #2d3436; text-decoration: none; font-weight: bold;}");
	        out.println("a:hover {color: #d63031;}");
	        out.println("</style>");
	        out.println("</head>");
	        out.println("<body>");
	        out.println("<div>");
	        out.println("<h2>All Student Records</h2>");

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(URL);
	            PreparedStatement ps = con.prepareStatement(QUERY);
	            ResultSet rs = ps.executeQuery();

	            out.println("<table>");
	            out.println("<tr><th>ID</th><th>Name</th><th>Age</th><th>Email</th><th>Phone</th><th>College</th><th>Branch</th></tr>");

	            boolean hasData = false;
	            while (rs.next()) {
	                hasData = true;
	                out.println("<tr>");
	                out.println("<td>" + rs.getInt("id") + "</td>");
	                out.println("<td>" + rs.getString("name") + "</td>");
	                out.println("<td>" + rs.getInt("age") + "</td>");
	                out.println("<td>" + rs.getString("email") + "</td>");
	                out.println("<td>" + rs.getString("phone") + "</td>");
	                out.println("<td>" + rs.getString("college") + "</td>");
	                out.println("<td>" + rs.getString("branch") + "</td>");
	                out.println("</tr>");
	            }

	            if (!hasData) {
	                out.println("<tr><td colspan='7' style='color:red;'>No student records found!</td></tr>");
	            }

	            out.println("</table>");
	            out.println("<a href='Student.html'>← Go Back</a>");

	            rs.close();
	            ps.close();
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	            out.println("<h3 style='color:red; text-align:center;'>Error fetching student data!</h3>");
	        }

	        out.println("</div>");
	        out.println("</body>");
	        out.println("</html>");
	}

}

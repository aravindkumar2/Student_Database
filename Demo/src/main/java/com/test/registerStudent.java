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
 * Servlet implementation class registerStudent
 */
@WebServlet("/registerStudent")
public class registerStudent extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public registerStudent() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		 response.setContentType("text/html");
			PrintWriter p=response.getWriter();
			int id= Integer.parseInt(request.getParameter("id"));
			int age= Integer.parseInt(request.getParameter("age"));
			String name=request.getParameter("name");
			String email=request.getParameter("email");
			String phone=request.getParameter("phone");
			String college=request.getParameter("college");
			String branch=request.getParameter("branch");
			final String URL="jdbc:mysql://localhost:3306/mainproject?user=root&password=5684";
			String quary="insert into student values(?,?,?,?,?,?,?)";
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection connection=DriverManager.getConnection(URL);
				PreparedStatement preparedStatement= connection.prepareStatement(quary);
				preparedStatement.setInt(1, id);
				preparedStatement.setString(2, name);
				preparedStatement.setInt(3, age);
				preparedStatement.setString(4, email);
				preparedStatement.setString(5, phone);
				preparedStatement.setString(6, college);
				preparedStatement.setString(7, branch);
				int row =preparedStatement.executeUpdate();
				System.out.println("one row inserted");
				if(row>0) {
					p.println("<h1 style=\"color: green;\">registered Successfully</h1>");
				}else {
					
					p.println("<h1 style=\"color: red;\">registered Successfully</h1>");
				}
				p.println("<center><a href=\"Student.html\">go to</a></center>");
				preparedStatement.close();
				connection.close();
			} catch (Exception e) {
				
				e.printStackTrace();
			}
			
			
	}

}

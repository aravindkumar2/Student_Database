package com.servelt;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class Calculation
 */
@WebServlet("/Calculation")
public class Calculation extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public Calculation() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
	    response.setContentType("text/html");
		PrintWriter p= response.getWriter();
		String str=request.getParameter("a");
	    int a=Integer.parseInt(str);
	    String str1=request.getParameter("b") ;
	    int b=Integer.parseInt(str1);
	    String op=request.getParameter("r");
	    switch(op){
	    case "+" : p.println("<h1>"+ a +" "+ op +" "+ b +" = " + " "+ (a+b) + "</h1>");break;
	    case "-" : p.println("<h1>"+ a +" "+ op +" "+ b +" = " + " "+ (a-b) + "</h1>");break;
	    case "*" : p.println("<h1>"+ a +" "+ op +" "+ b +" = " + " "+ (a*b) + "</h1>");break;
	    case "/" : p.println("<h1>"+ a +" "+ op +" "+ b +" = " + " "+ (a/b) + "</h1>");break;
	    case "%" : p.println("<h1>"+ a +" "+ op +" "+ b +" = " + " "+ (a%b) + "</h1>");break;
	    }
	    p.println("<br><a href=\"Calculator.html\">goto</h1>");
	    
	}

}

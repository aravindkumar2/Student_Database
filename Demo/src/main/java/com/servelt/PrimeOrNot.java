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
 * Servlet implementation class PrimeOrNot
 */
@WebServlet("/PrimeOrNot")
public class PrimeOrNot extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public PrimeOrNot() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {	
		    response.setContentType("text/html");
			PrintWriter p=response.getWriter();
			String str= request.getParameter("input");
			int n=Integer.parseInt(str);
			int c=0;
			for(int i=1;i<=n;i++) {
				if(n%i==0) {
					c++;
				}
			}
			if(c==2) {
			p.println("Prime");
			}else {
				p.println("not Prime");
			}
			p.println("<br><a href=\"primeNumber.html\">goto</a>");
	}

}

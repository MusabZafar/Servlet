package com.telusko;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.tomcat.util.http.parser.Cookie;
@WebServlet("/sq")
public class SqServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		
		
//		int k=(int)req.getAttribute("k");
//		int k=Integer.parseInt(req.getParameter("k"));
//		HttpSession session = req.getSession();
//		int k=(int)session.getAttribute("k");
		
	
		int k=0;
		javax.servlet.http.Cookie[] cookies=req.getCookies();
		for(javax.servlet.http.Cookie c : cookies) {
			if(c.getName().equals("k"))
				k=Integer.parseInt(c.getValue());
			}
		
		k = k*k;
		PrintWriter out=res.getWriter();
		out.println("Square is " + k);
		
		
		System.out.println("sq called");
	}

}
  
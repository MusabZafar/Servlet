package com.telusko;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/add")
public class AddServlet extends HttpServlet {
	//service is a method belongs to servlet life cycle
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		int i=Integer.parseInt(req.getParameter("num1"));
		int j=Integer.parseInt(req.getParameter("num2"));
		
		int k=i+j;
//		for output on server side we used response.getWriter() instead of System.out.println
		// res.getWriter() getwriter return an object of printwriter
		//PrintWriter out=res.getWriter();
		
//		PrintWriter out = null;
//		try {
//			out = res.getWriter();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		out.println("result is" + k);
	
//		req.setAttribute("k", k);
//		RequestDispatcher rd=req.getRequestDispatcher("sq");
//		rd.forward(req,res);
		
//		HttpSession session=req.getSession();
//		session.setAttribute("k", k);
		
		Cookie cookie=new Cookie("k",k + "");
		res.addCookie(cookie);
		
		res.sendRedirect("sq?k="+k);//session managment
		
		
	}

}

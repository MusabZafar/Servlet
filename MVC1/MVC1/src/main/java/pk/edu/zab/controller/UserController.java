package pk.edu.zab.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class UserController extends HttpServlet {
	private String view,kase,controller;
	private String username;
	private String password;
	// DAO UserDAO

	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("UserController invoked");
		System.out.println("View: "+request.getAttribute("view")); 
		
		kase = (String) request.getAttribute("kase");
		
		if(kase.equals("auth")){
			username = request.getParameter("username");
			password = request.getParameter("password");
		}else if(kase.equals("login")){
			
			view = (String) request.getAttribute("view");
			request.getRequestDispatcher(view).forward(request, response);
			
			
		}else if(kase.equals("logout")){
			
			view = (String) request.getAttribute("view");
			request.getRequestDispatcher(view).forward(request, response);
			
		}else if(kase.equals("profile")){
			
			view = (String) request.getAttribute("view");
			request.getRequestDispatcher(view).forward(request, response);
			
		}else if(kase.equals("register-success")){
			
		}else if(kase.equals("changepassword")){
			
		}else if(kase.equalsIgnoreCase("signup")){
			
		}else if(kase.equals("verify")){
			
		}else if(kase.equals("forgetpassword")){
			
		}else if(kase.equals("reset-pass")){
			
		}else if(kase.equals("complete-reset-pass")){
			
		}else{
				System.out.println("not of the Usercontroller cases are fired");
		}
		
	}

	
	

}

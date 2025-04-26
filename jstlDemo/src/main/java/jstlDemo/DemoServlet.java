package jstlDemo;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
@WebServlet("/DemoServlet")
public class DemoServlet extends HttpServlet{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//JSTL->JSP Standard Library
		
//		String name= "Navin" ;
		List<Student> studs=Arrays.asList(new Student(1,"Navin"),new Student(2,"Musab"),new Student(3,"Ali"));
		
//		Student s=new Student(1,"Navin");
		request.setAttribute("student",studs);
		RequestDispatcher rd=request.getRequestDispatcher("display.jsp");
		rd.forward(request, response);
		
	}
	

}

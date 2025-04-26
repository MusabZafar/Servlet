import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	// http://localhost:8080/first/MyServlet?num1=10&num2=12
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("get method invoked");
		String num1 = request.getParameter("num1");
		String num2 = request.getParameter("num2");
		
		int n1 = Integer.parseInt(num1); 
		int n2 = Integer.parseInt(num2);		
		
	PrintWriter out =  response.getWriter();
	
	out.println("<html>");
	out.println("<body>");
	out.println("<h1>Hello World</h1>"+(n1+n2));
	out.println("</body>");
	out.println("</html>");
		
	}

	
	

}


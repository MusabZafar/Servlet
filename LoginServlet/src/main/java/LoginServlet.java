

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private String name="zubair";
	private String pass="ahmed";
       
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			PrintWriter out = response.getWriter();
			out.println("<html>");
			out.println("<body>");
			out.println("<form action='LoginServlet' method='post'>");
			out.println("Username: <input type='text' name='username'><br>");
			out.println("Password<input type='text' name='password'><br>");
			
			out.println("<input type='submit'>");
			out.println("</body>");
			out.println("</html>");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String username = request.getParameter("username");
	String password = request.getParameter("password");
	
	System.out.println(username+" "+name);
	System.out.println(password+" "+pass);
	
	//step 0
	//step 1
	// step 2 fire a query select * from usere where username='"+request.getParameter("username")+"' and password='ahmed' 
	// setp resultset 
	
	if(username.equals(name)&&password.equals(pass)) { // if(rs.next())
		System.out.println("credentials matched");
	}else {
		System.out.println("credentials didn't match");
	}
	}

}

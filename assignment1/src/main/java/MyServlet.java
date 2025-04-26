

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
	private String name="zubair";
	private String pass="ahmed";
       
   

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<body>");
		out.println("<form action='MyServlet' method='post'>");
		out.println("<input type='text' name='username'>");
		out.println("<input type='text' name='password'>");
		out.println("<input type='submit'>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
		
		
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		//match this info with yours
		if(username.equals(name)&&password.equals(pass)){
			//success
			System.out.println("login info matched");
		}else {
			//failure
			System.out.println("login info doesn't matched");
		}
	}

}


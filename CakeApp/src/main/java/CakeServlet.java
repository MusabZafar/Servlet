

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/CakeServlet")
public class CakeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private List<Cake> cakes = new ArrayList<>(); 

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String cakename=request.getParameter("cakename");
		String cakeprice=request.getParameter("cakeprice");
		Cake aCake = new Cake(cakename,cakeprice);
		cakes.add(aCake);
		System.out.println(cakes);
	}

}

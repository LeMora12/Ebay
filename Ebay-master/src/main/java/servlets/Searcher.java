package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import main.SQL;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Searcher
 */
@WebServlet("/Searcher")
public class Searcher extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Searcher() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("application/json");
		SQL sql = new SQL();
		if(!Boolean.parseBoolean(request.getParameter("isCategorie"))) {
			String searchValue = request.getParameter("search").toLowerCase();
			String products = sql.getProducts(searchValue);
			
			PrintWriter out = response.getWriter();
			out.print(products);
		}else {
			int searchValue = Integer.parseInt(request.getParameter("search"));
			String products = sql.getProductsByCategory(searchValue);
			
			PrintWriter out = response.getWriter();
			out.print(products);
		}
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

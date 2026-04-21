package servlets;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DBConnection.DbClass;

/**
 * Servlet implementation class PoliceLogin
 */
@WebServlet("/BranchLogin")
public class BranchLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BranchLogin() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
		String email = request.getParameter("email");
		String pass = request.getParameter("password");
		
		try
		{
			Connection conn = DbClass.getConnect(); 
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("select * from police where email='"+email+"' and password='"+pass+"'");
			if(rs.next())
			{
				System.out.println("Valid user found..!!");
				response.sendRedirect("welcomeBranch.jsp");
			}
			else
			{
				System.out.println("Invalid user found..!!");
				response.sendRedirect("Branchlogin.jsp");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}

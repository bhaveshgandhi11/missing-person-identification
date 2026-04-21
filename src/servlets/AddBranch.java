package servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DBConnection.DbClass;



/**
 * Servlet implementation class AddBranch
 */
@WebServlet("/AddBranch")
public class AddBranch extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddBranch() {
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
		int id=0;
		try
		{
			String branchna=request.getParameter("brna");
			String branchadd=request.getParameter("bradd");
			String mobnum=request.getParameter("mobno");
			String state=request.getParameter("state");
			String city=request.getParameter("city");
			String emailid=request.getParameter("email");
			String password=request.getParameter("pass");
			
		
			HttpSession session = request.getSession(true); // reuse existing
		
			session.setAttribute("user",mobnum);
			Connection conn=DbClass.getConnect();
		
			String sql="select Branch_Name from police where Branch_Name='"+branchna+"'";
		
			PreparedStatement ps=conn.prepareStatement(sql);
			ResultSet r= ps.executeQuery();
		
			if(r.next())
			{
				request.getSession().setAttribute("msg", "Duplicate Branch Name, Record Already Exist..!!");
        		response.sendRedirect("addBranch.jsp"); 
			}
			else
			{
				PreparedStatement ps1=conn.prepareStatement("insert into police values(?,?,?,?,?,?,?,?)");
				ps1.setInt(1,id);
				ps1.setString(2,branchna);
				ps1.setString(3,branchadd);
				ps1.setString(4,mobnum);
				ps1.setString(5,city);
				ps1.setString(6,state);
				ps1.setString(7,emailid);
				ps1.setString(8,password);
			
				int n= ps1.executeUpdate();
				System.out.println("Recort inserted");
				
				if(n>0)
				{
					request.getSession().setAttribute("msg", "Record Inserted Successfully..!!");
					response.sendRedirect("addBranch.jsp"); 
				}
				else
				{
					request.getSession().setAttribute("msg", "Record Failed To Insert..!!");
					response.sendRedirect("addBranch.jsp"); 
				}
			}
			/*PreparedStatement ps2=conn.prepareStatement("ALTER TABLE police AUTO_INCREMENT = 1;");
			ps2.executeUpdate();*/
			
		}
		catch (SQLException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

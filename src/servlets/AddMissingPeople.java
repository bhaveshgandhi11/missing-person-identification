package servlets;
import java.io.*;
import java.io.FileOutputStream;
//import java.util.List;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
//import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
//import javax.servlet.http.*;
//import org.apache.commons.fileupload.FileItem;
//import org.apache.commons.fileupload.disk.DiskFileItemFactory;
//import org.apache.commons.fileupload.servlet.ServletFileUpload;
import DBConnection.DbClass;
import servlets.Getvalues;
/**
 * Servlet implementation class AddCriminals
 */
@WebServlet("/AddMissingPeople")
@MultipartConfig(maxFileSize = 1024*1024*10,//10MB
fileSizeThreshold=1024*1024*2,	//2MB
maxRequestSize=1024*1024*50) //50MB

public class AddMissingPeople extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddMissingPeople() {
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
		String img=" ";
		String doc=" ";
	String fna=request.getParameter("fname");
	String lna=request.getParameter("lname");
	String dadna=request.getParameter("faname");
	String momna=request.getParameter("Momname");
	String relative=request.getParameter("relname");
	String Age=request.getParameter("age");
	String Gender=request.getParameter("gender");
	String eyecol=request.getParameter("eyecol");
	String haircol=request.getParameter("hcol");
	String height=request.getParameter("ht");
	String weight=request.getParameter("wt");
	String bloodgr=request.getParameter("bgrp");
	String birthmark=request.getParameter("birthmrk");
	String phone=request.getParameter("phno");
	String address=request.getParameter("add");
	String city=request.getParameter("city");
	String state=request.getParameter("state");
	String national=request.getParameter("nation");
	String occupation=request.getParameter("occup");
	String lastseen=request.getParameter("lastloc");
	String missdate= request.getParameter("dom");
		
		try
		{
	
			//HttpSession session = request.getSession(true); // reuse existing
		
			//session.setAttribute("user",phone);
			Connection conn=DbClass.getConnect();
		
			String sql="select First_Name,Last_Name from missingpeople where First_Name='"+fna+"' and Last_Name='"+lna+"'";
		
			PreparedStatement ps=conn.prepareStatement(sql);
			ResultSet r= ps.executeQuery();
		
			if(r.next())
			{
				request.getSession().setAttribute("msg", "Duplicate Person Name, Record Already Exist..!!");
        		response.sendRedirect("addMissingPeople.jsp"); 
			}
			else
			{
				PreparedStatement ps1=conn.prepareStatement("insert into missingpeople values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
				ps1.setInt(1,id);
				ps1.setString(2,fna);
				ps1.setString(3,lna);
				ps1.setString(4,dadna);
				ps1.setString(5,momna);
				ps1.setString(6,relative);
				ps1.setString(7,Age);
				ps1.setString(8,Gender);
				ps1.setString(9,eyecol);
				ps1.setString(10,haircol);
				ps1.setString(11,height);
				ps1.setString(12,weight);
				ps1.setString(13,bloodgr);
				ps1.setString(14,birthmark);
				ps1.setString(15,phone);
				ps1.setString(16,address);
				ps1.setString(17,city);
				ps1.setString(18,state);
				ps1.setString(19,national);
				ps1.setString(20,occupation);
				ps1.setString(21,lastseen);
				ps1.setString(22,missdate);
				ps1.setString(23,img);
				ps1.setString(24,doc);
				String personname=fna+" "+lna;
				Getvalues.setName(personname);
				System.out.println("personname"+personname);
				
				int n = ps1.executeUpdate();
				ResultSet rs=ps1.executeQuery("select * from missingpeople");
				if(rs.last()){
				 id=rs.getInt("id");
				}
				Getvalues.setId(id);
				//System.out.println("Recort inserted");
				
				if(n>0)
				{
					//Getvalues.setId(id);
					request.getSession().setAttribute("msg", "Record Inserted Successfully..!!");
					response.sendRedirect("addMissingPeople.jsp"); 
				}
				else
				{
					request.getSession().setAttribute("msg", "Record Failed To Insert..!!");
					response.sendRedirect("addMissingPeople.jsp"); 
				}
				
			}
			/*String sql1="select id from missingpeople where First_Name='"+fna+"' and Last_Name='"+lna+"'";
			PreparedStatement ps2=conn.prepareStatement(sql1);
			ResultSet rs= ps.executeQuery();
			Getvalues.setId(rs.getInt("id"));
			//PreparedStatement ps2=conn.prepareStatement(sql2);*/
		}
		catch (SQLException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}

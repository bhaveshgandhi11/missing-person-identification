package servlets;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import javax.servlet.http.*;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import DBConnection.DbClass;

/**
 * Servlet implementation class AddCriminals
 */
@WebServlet("/AddCriminals")
@MultipartConfig(maxFileSize = 16177215) 
public class AddCriminals extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddCriminals() {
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
		
		String fna=request.getParameter("fname");
		String lna=request.getParameter("lname");
		String Age=request.getParameter("age");
		String Gender=request.getParameter("gender");
		String height=request.getParameter("ht");
		String weight=request.getParameter("wt");
		String eyecol=request.getParameter("eyecol");
		String haircol=request.getParameter("hcol");
		String scars=request.getParameter("birthmrk");
		String national=request.getParameter("nation");
		String chargedes=request.getParameter("cnd");
		String arrestdate =request.getParameter("arrest");
		String releasedate =request.getParameter("release");
		
		String fname = fna+" "+lna+"/";
		String fpath = "C:/Users/Shreya Jade/workspace/CriminalDetectionSystem/WebContent/criminalpeopleimg/"+fname;
		File f1 = new File(fpath);  
		 boolean bool = f1.mkdir();  
	      if(bool){  
	         System.out.println("Folder is created successfully at "+fpath);  
	      }else{  
	         System.out.println("Error Found!");  
	      }  
		
		int id=0;
		Part file=request.getPart("image1");
		//String filename=extractfilename(file);
		String filename=getSubmittedFileName(file);
		System.out.println(filename);
		String uploadPath=fpath+filename;
	try{
		FileOutputStream fos=new FileOutputStream(uploadPath);
		InputStream is =file.getInputStream();
		byte[] data=new byte[is.available()];
		is.read(data);
		fos.write(data);
		fos.close();
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
		
		
		try
		{
	
			//HttpSession session = request.getSession(true); // reuse existing
		
			//session.setAttribute("user",phone);
			Connection conn=DbClass.getConnect();
		
			String sql="select First_Name,Last_Name from criminaldetails where First_Name='"+fna+"' and Last_Name='"+lna+"'";
		
			PreparedStatement ps=conn.prepareStatement(sql);
			ResultSet r= ps.executeQuery();
		
			if(r.next())
			{
				request.getSession().setAttribute("msg", "Duplicate Person Name, Record Already Exist..!!");
        		response.sendRedirect("addCriminals.jsp"); 
			}
			else
			{
				PreparedStatement ps1=conn.prepareStatement("insert into criminaldetails values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
				ps1.setInt(1,id);
				//ps1.setString(3,filename);
				ps1.setString(2,fna);
				ps1.setString(3,lna);
				ps1.setString(4,Age);
				ps1.setString(5,Gender);
				ps1.setString(6,national);
				ps1.setString(7,height);
				ps1.setString(8,weight);
				ps1.setString(9,eyecol);
				ps1.setString(10,haircol);
				ps1.setString(11,scars);
				ps1.setString(12,chargedes);
				ps1.setString(13,arrestdate);
				ps1.setString(14,releasedate);
				ps1.setString(15,filename);
				
				int n= ps1.executeUpdate();
				//System.out.println("Recort inserted");
				
				if(n>0)
				{
					request.getSession().setAttribute("msg", "Record Inserted Successfully..!!");
					response.sendRedirect("addCriminals.jsp"); 
				}
				else
				{
					request.getSession().setAttribute("msg", "Record Failed To Insert..!!");
					response.sendRedirect("addCriminals.jsp"); 
				}
			}
		}
		catch (SQLException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	private String getSubmittedFileName(Part file) {
        
        for(String cd:file.getHeader("content-disposition").split(";"))
        {
        	if(cd.trim().startsWith("filename"))
        	{
        		String filename=cd.substring(cd.indexOf('=')+1).trim().replace("\"", "");
        				return filename.substring(filename.lastIndexOf('/')+1).substring(filename.lastIndexOf('\\')+1);
        	}
        	}
        	return null;
        }
	
	/*private String extractfilename(Part file1) {
        String cd1=file1.getHeader("content-disposition");
        String[] items1=cd1.split(";");
        for(String string1:items1)
        {
        	if(string1.trim().startsWith("filename"))
        	{
        		return string1.substring(string1.indexOf("=")+ 2,string1.length()-1);
        	}
        }
        return " ";
    }*/


}

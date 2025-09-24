package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import dao.MVCBoardDAO;
import dto.MVCBoardDTO;

/**
 * Servlet implementation class ViewController
 */
@WebServlet("/view.do")
public class ViewController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		int idx=Integer.parseInt(request.getParameter("idx"));
		MVCBoardDAO dao=new MVCBoardDAO();
		int result=dao.updateVisitCount(idx);
		MVCBoardDTO dto=null;
		if(result==1) {
			dto=dao.getBoard(idx);
			
			String ext=null;
			String fileName=dto.getSfile();
			if(fileName!=null) {
				ext=fileName.substring(fileName.lastIndexOf(".")+1);
			}
			String[] extStr= {"png","jpg","gif"};
			
			List<String> extList=Arrays.asList(extStr);
			boolean isImage=false;
			if(extList.contains(ext)) {
				isImage=true;
			}
			
			request.setAttribute("dto", dto);
			request.setAttribute("isImage", isImage);
			request.getRequestDispatcher("/mvcboard/View.jsp").forward(request, response);
		}else {
			response.sendRedirect("./list.do");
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

package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utils.FileUtils;
import utils.JSFunction;

import java.io.IOException;

import dao.MVCBoardDAO;
import dto.MVCBoardDTO;

/**
 * Servlet implementation class EditController
 */
@WebServlet("/edit.do")
@MultipartConfig(
		maxFileSize=1024*1024*5,
		maxRequestSize=1024*1024*10
)
public class EditController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditController() {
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
		MVCBoardDTO dto=dao.getBoard(idx);
		request.setAttribute("dto", dto);
		request.getRequestDispatcher("/mvcboard/Edit.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		String saveDirectory=request.getServletContext().getRealPath("/Uploads");
		String originalFileName = "";
		
		try {
			originalFileName=FileUtils.uploadFile(request, saveDirectory);
			
		}catch (Exception ex) {
			// TODO: handle exception
			ex.printStackTrace();
		}
		int idx=Integer.parseInt(request.getParameter("idx"));
		String name=request.getParameter("name");
		String title=request.getParameter("title");
		String content=request.getParameter("content");
		String prevOfile=request.getParameter("prevOfile");
		String prevSfile=request.getParameter("prevSfile");
		
		HttpSession session=request.getSession();
		String pass=(String)session.getAttribute("pass");
		
		MVCBoardDTO dto=new MVCBoardDTO();
		dto.setIdx(idx);
		dto.setName(name);
		dto.setTitle(title);
		dto.setContent(content);
		dto.setPass(pass);
		
		if(originalFileName != "") {
			 String savedFilename=FileUtils.renameFile(saveDirectory, originalFileName);
			 dto.setOfile(originalFileName);
			 dto.setSfile(savedFilename);
			 FileUtils.deleteFile(request, saveDirectory, prevSfile);
		}else {
			dto.setOfile(prevOfile);
			dto.setSfile(prevSfile);
		}
		MVCBoardDAO dao=new MVCBoardDAO();
		int result=dao.updatePost(dto);
		dao.close();
		
		if(result==1) {
			session.removeAttribute("pass");
			response.sendRedirect("./view.do?idx="+idx);
		}else {
			JSFunction.alertLocation(response, "비밀번호 검정을 다시 진행해주세요.", "./view.do?idx="+idx);
		}
	}

}

package controller;

import jakarta.servlet.ServletException;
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
 * Servlet implementation class PassCountroller
 */
@WebServlet("/pass.do")
public class PassController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PassController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		request.setAttribute("mode", request.getParameter("mode"));
		request.getRequestDispatcher("/mvcboard/Pass.jsp").forward(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		int idx=Integer.parseInt(request.getParameter("idx"));
		String mode=request.getParameter("mode");
		String pass=request.getParameter("pass");
		
		MVCBoardDAO dao=new MVCBoardDAO();
		boolean confirmed=dao.confirmPassword(pass, idx);
		dao.close();
		
		if(confirmed) {
			if(mode.equals("edit")) {
				HttpSession session=request.getSession();
				session.setAttribute("pass", pass);
				response.sendRedirect("./edit.do?idx="+idx);
			}else if(mode.equals("delete")) {
				dao=new MVCBoardDAO();
				MVCBoardDTO dto=dao.getBoard(idx);
				int result=dao.deletePost(idx);
				dao.close();
				if(result==1) {
					String savaFileName=request.getServletContext().getRealPath("/Uploads");
					String sname=dto.getSfile();
					FileUtils.deleteFile(request, savaFileName, sname);
					dao.deletePost(idx);
				}
				JSFunction.alertLocation(response, "삭제되었습니다", "./list.do");
			}
		}else {
			JSFunction.alertBack(response, "비밀번호 검증에 실패했습니다.");
		}
	}

}

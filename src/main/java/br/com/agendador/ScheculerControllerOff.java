package br.com.agendador;

import java.io.IOException;
import java.util.concurrent.ScheduledThreadPoolExecutor;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ScheculerControllerOff
 */
@WebServlet("/ScheculerControllerOff")
public class ScheculerControllerOff extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ScheculerControllerOff() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext servletContext = request.getServletContext();
		ScheduledThreadPoolExecutor scheduled = (ScheduledThreadPoolExecutor) servletContext.getAttribute("agendador1");
		scheduled.shutdown();
		System.out.println("Agendador1 finalizado");
		servletContext.removeAttribute("agendador1");
		System.out.println("Agendador1 retirado do contexto");
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

}

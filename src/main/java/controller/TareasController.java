package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Tarea;
import dao.TareasDao;

/**
 * Servlet implementation class Controlador
 */
@WebServlet("/tareas")
public class TareasController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TareasController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Map<String,Object> flash = new HashMap<String,Object>();
		
		
		TareasDao dao= new TareasDao();

		String action = nullSafe(request.getParameter("action"));
		
		
		switch(action) {
		
		case "create":
			crear(request, flash);
			break;
		case "complete":
			handleComplete(request, flash);
			break;
				
		
		}
		
		
		HttpSession session = request.getSession();
		session.setAttribute("FLASH", flash);
		response.sendRedirect(request.getContextPath() + "/tareas");
		}
		
		
	private void crear(HttpServletRequest request,Map<String,Object> flash) {
		
		String descripcion = nullSafe(request.getParameter("descripcion"));
		String titulo = nullSafe(request.getParameter("titulo"));
		
		TareasDao dao= new TareasDao();
		
		
		
		try {
			
			Tarea tarea = new Tarea();
			
			tarea.setDescripcion(descripcion);
			
			tarea.setTitulo(titulo);
			
			tarea.setEstado("PENDIENTE");
			
			Date date = new Date();
			
			tarea.setFechaCreacion(date);
			
			dao.insert(tarea);
			
			flash.put("data", Map.of("titulo",titulo,"descripcion",descripcion));
			
			
		}catch(Exception e) {
			
			flash.put("error", Map.of("titulo",e.getMessage()));
			
		}
		
		flash.put("success","Todo correcto");
		
		
		
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String estado=nullSafe(request.getParameter("estado"));
		
		
		TareasDao dao= new TareasDao();
		
		request.setAttribute("total", TareasDao.totalTareas());
		
		request.setAttribute("completadas", TareasDao.totalTareasCompletadas());
		
		List<Tarea> tareas= dao.findAll(estado);
		request.setAttribute("tareas", dao.findAll(estado));
		
		HttpSession session = request.getSession(false);
		if (session != null) {
			Object flash = session.getAttribute("FLASH");
			if (flash != null) {
				request.setAttribute("flash", flash);
				session.removeAttribute("FLASH");
			}
		}
		
		
		request.getRequestDispatcher("/WEB-INF/views/tareas.jsp").forward(request, response);
		
	}
	
	private String nullSafe(String s) { return s == null ? "" : s.trim(); }
	

    private void handleComplete(HttpServletRequest request,Map<String,Object> flash) throws IOException {
        
    	int id = Integer.parseInt(nullSafe(request.getParameter("id")));
    	
    	TareasDao dao = new TareasDao();
    	
    	try {
    		
    		dao.marcarCompletada(id);
    		
    		flash.put("success", "Tarea completada");
    		
    	}catch(Exception e) {
    		
    		flash.put("error",Map.of("titulo",e.getMessage()));
    		
    	}
    	
    	
    	
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	
	}
package servlets;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import logica.Controladora;
import logica.Turno;



@WebServlet(name = "SvTurnosPorOdontologo", urlPatterns = {"/SvTurnosPorOdontologo"})
public class SvTurnosPorOdontologo extends HttpServlet {
Controladora control= new Controladora();
  
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

         // 1. Recibir el id del odontólogo
        String idStr = request.getParameter("id");
        int idOdontologo = Integer.parseInt(idStr);

        // 2. Consultar la lista de turnos (lógica)
        Controladora control = new Controladora(); // tu clase de lógica
        List<Turno> listaTurnos = control.obtenerTurnosPorOdontologo(idOdontologo);
         response.setContentType("application/json");
         PrintWriter out = response.getWriter();


        // 3. Guardar la lista en la request o sesión
        HttpSession sesion=request.getSession();
        request.setAttribute("listaTurnos", listaTurnos);

        // 4. Redirigir al JSP que muestra los turnos
        request.getRequestDispatcher("verTurnosPorOdontologo.jsp").forward(request, response);
        Gson gson = new Gson();
        out.println(gson.toJson(listaTurnos));
    }

       
    

    
    

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

   
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

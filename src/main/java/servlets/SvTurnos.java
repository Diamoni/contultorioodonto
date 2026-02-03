package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import logica.Controladora;
import logica.Odontologo;
import logica.Paciente;
import logica.Turno;


@WebServlet(name = "SvTurnos", urlPatterns = {"/SvTurnos"})
public class SvTurnos extends HttpServlet {
Controladora control= new Controladora();
 
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
   

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Turno>listaTurnos= new ArrayList<Turno>();
        listaTurnos=control.traerTurnos();
        

        HttpSession sesion =request.getSession();
        sesion.setAttribute("listaTurnos", listaTurnos);

        response.sendRedirect("verTurnos.jsp");


      
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Turno turn= new Turno();
        String fechaTurno= request.getParameter("fechaTurno");
        Date fechaTurn= null;
        if (fechaTurno!= null && !fechaTurno.isEmpty()) {
        fechaTurn = java.sql.Date.valueOf(fechaTurno); // formato esperado: yyyy-MM-dd
}
        String horaTurn= request.getParameter("horaTurno");
        if(horaTurn!=null&&!horaTurn.isEmpty()){
            Time horaTurno= Time.valueOf(LocalTime.parse(horaTurn));
            turn.setHora_turno(horaTurno);
        }
        String motivoConsul= request.getParameter("motivoConsul");
        int idOdonto=Integer.parseInt(request.getParameter("IdOdontologo"));
        int idPaciente=Integer.parseInt(request.getParameter("idPaciente"));
        Odontologo odonto=control.buscarOdontologo(idOdonto);
        Paciente paci= control.buscarPaciente(idPaciente);
        turn.setOdonto(odonto);
        turn.setPaciente(paci);

        
        control.crearTurno(fechaTurno,horaTurn,motivoConsul,idOdonto,idPaciente);

        response.sendRedirect("index.jsp");


    }

  
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

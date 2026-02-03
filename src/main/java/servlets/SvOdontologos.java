package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Time;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import logica.Controladora;
import logica.Horario;
import logica.Odontologo;


@WebServlet(name = "SvOdontologos", urlPatterns = {"/SvOdontologos"})
public class SvOdontologos extends HttpServlet {
    Controladora control= new Controladora();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
  
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Odontologo>listaOdontologos= new ArrayList<Odontologo>();
        listaOdontologos=control.traerOdontologos();

        HttpSession misesion=request.getSession();
        misesion.setAttribute("listaOdontologos", listaOdontologos);


         response.sendRedirect("verOdontologos.jsp");
       

    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //Instanciar datos clase persona
       String cedula= request.getParameter("cedula");
       String nombre=request.getParameter("nombre");
       String apellido=request.getParameter("apellido");
       Odontologo odontologo= new Odontologo();
       String fecha=request.getParameter("fechanac");
       if(fecha != null && !fecha.isEmpty()){
           java.sql.Date fechaSql=  java.sql.Date.valueOf(fecha);
           java.util.Date fechaU= new java.util.Date(fechaSql.getTime());
           odontologo.setFecha_nac(fechaU);
       }else{
           System.out.println("null");
       }
       //Instanciar datos odontologo
       String especialidad= request.getParameter("especialidad");

       //Instanciar datos clase usuario
     String correo_electronico=request.getParameter("correo_electronico");
     String celular= request.getParameter("celular");
     String contrasenia= request.getParameter("contrasenia");
     String repetir_contrasenia= request.getParameter("repetir_contrasenia");
     String rol= request.getParameter("rol");
       
       //Horario asociado
       Horario horario= new Horario();

       String horaIn= request.getParameter("horaIni");
        System.out.println("Hora recibida: "+ horaIn);
        
       if(horaIn != null && !horaIn.isEmpty()){
           Time horaIni= Time.valueOf(LocalTime.parse(horaIn));
           horario.setHorario_inicio(horaIni);
       }
       
        String horaFi=request.getParameter("horaFin");
        System.out.println("Hora recibida: "+ horaFi);

        if(horaFi != null && !horaFi.isEmpty()){
           Time horaFin= Time.valueOf(LocalTime.parse(horaFi));
           horario.setHorario_fin(horaFin);
        }

      control.crearOdontologo(cedula,nombre,apellido,fecha,especialidad,
     correo_electronico,celular,contrasenia,repetir_contrasenia,rol,horaIn,horaFi);

        response.sendRedirect("index.jsp");
    }

 
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

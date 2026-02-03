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
import logica.Controladora;
import logica.Horario;
import logica.Odontologo;
import logica.Usuario;


@WebServlet(name = "SvEditOdontologos", urlPatterns = {"/SvEditOdontologos"})
public class SvEditOdontologos extends HttpServlet {
    Controladora control= new Controladora();

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id= Integer.parseInt(request.getParameter("id_edit"));
        Odontologo odonto=control.traerOdontologo(id);

       HttpSession misesion=request.getSession();
       misesion.setAttribute("odontoEditar", odonto);
       misesion.setAttribute("usuarioEditar", odonto.getUnUsuario());
       misesion.setAttribute("horarioEditar", odonto.getUnHorario());

        response.sendRedirect("editarOdontologos.jsp");
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
// Datos persona
String cedula = request.getParameter("cedula");
String nombre = request.getParameter("nombre");
String apellido = request.getParameter("apellido");

// Fecha de nacimiento
String fecha = request.getParameter("fechanac");
Date fechaNac = null;
if (fecha != null && !fecha.isEmpty()) {
    fechaNac = java.sql.Date.valueOf(fecha); // formato esperado: yyyy-MM-dd
}

// Datos odontólogo
String especialidad = request.getParameter("especialidad");

// Datos usuario
 String correo_electronico=request.getParameter("correo_electronico");
 String celular= request.getParameter("celular");
 String contrasenia= request.getParameter("contrasenia");
 String repetir_contrasenia= request.getParameter("repetir_contrasenia");
 String rol= request.getParameter("rol");

// Horario
String horaIn = request.getParameter("horaIni");
String horaFi = request.getParameter("horaFin");
Time horaIni = null;
Time horaFin = null;

if (horaIn != null && !horaIn.isEmpty()) {
    horaIni = Time.valueOf(LocalTime.parse(horaIn.length() == 5 ? horaIn + ":00" : horaIn));
}
if (horaFi != null && !horaFi.isEmpty()) {
    horaFin = Time.valueOf(LocalTime.parse(horaFi.length() == 5 ? horaFi + ":00" : horaFi));
}

// Recuperar objetos de sesión
Odontologo odonto = (Odontologo) request.getSession().getAttribute("odontoEditar");
Usuario usu = odonto.getUnUsuario();
Horario horario = odonto.getUnHorario();

// Actualizar datos
odonto.setCedula(cedula);
odonto.setNombre(nombre);
odonto.setApellido(apellido);
odonto.setFecha_nac(fechaNac);
odonto.setEspecialidad(especialidad);

usu.setCorreo_electronico(correo_electronico);
usu.setCelular(celular);
usu.setContrasenia(contrasenia);
usu.setRepetir_contrasenia(repetir_contrasenia);
usu.setRol(rol);

horario.setHorario_inicio(horaIni);
horario.setHorario_fin(horaFin);

control.editarOdontologo(odonto);

response.sendRedirect("verOdontologos.jsp");

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

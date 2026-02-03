package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import logica.Controladora;
import logica.Paciente;
import logica.Responsable;


@WebServlet(name = "SvEditPacientes", urlPatterns = {"/SvEditPacientes"})
public class SvEditPacientes extends HttpServlet {
Controladora control= new Controladora();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
   
    }

 
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id= Integer.parseInt(request.getParameter("id_edit"));
        Paciente paci=control.traerPaciente(id);

        HttpSession sesion=request.getSession();
        sesion.setAttribute("paciEditar", paci);
        sesion.setAttribute("responEditar", paci.getUnResponsable());

        response.sendRedirect("editarPaciente.jsp");

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        //Instanciar datos del responsable
       Responsable respon= new Responsable();
       String documento= request.getParameter("docNum");
       if(documento!=null && !documento.isEmpty()){
       respon.getCedula();
       }else{
       }
       String nombre= request.getParameter("nombreR");
       String apellido= request.getParameter("apellidoR");
       String telefono= request.getParameter("telefono");
       String correo_electronico= request.getParameter("correo_electronico");
       String parentesco= request.getParameter("parentesco");
       String fecha= request.getParameter("fechanac");
       LocalDate fechaNac=null;
        if(fecha != null && !fecha.isEmpty()){
           fechaNac=LocalDate.parse(fecha);
           respon.setFecha_nac(java.sql.Date.valueOf(fechaNac));
       }
        //Instanciar datos del Paciente
       Paciente paci= new Paciente();
       String tieneEps=request.getParameter("eps");
       boolean eps=Boolean.parseBoolean(tieneEps);
       paci.setTiene_EPS(eps);
       String documentoP= request.getParameter("docNumP");
         if(documentoP!=null && !documentoP.isEmpty()){
       respon.getCedula();
       }else{
       }
       String nombreP= request.getParameter("nombreP");
       String apellidoP= request.getParameter("apellidoP");
       String telefonoP= request.getParameter("telefonoP");
       String correo_electronicoP= request.getParameter("correo_electronicoP");
       String fechaNP= request.getParameter("fechanacP");
        LocalDate fechaNacP=null;
        if(fechaNP != null && !fechaNP.isEmpty()){
           fechaNacP=LocalDate.parse(fechaNP);
           paci.setFecha_nac(java.sql.Date.valueOf(fechaNacP));
       }
       String rh= request.getParameter("rh");

       //Recuperar datos de sesion
       Paciente paciente=(Paciente) request.getSession().getAttribute("paciEditar");
       Responsable resp = paciente.getUnResponsable();
       if (resp == null) {
        resp = new Responsable(); // inicializar si no existe
       paciente.setUnResponsable(resp);
}
       //Actualizar datos responsable
       resp.setNombre(nombre);
       resp.setApellido(apellido);
       resp.setTelefono(telefono);
       resp.setCorreo_electronico(correo_electronico);
       resp.setParentesco(parentesco);
       
       //Actualizar datos del paciente
       paciente.setTiene_EPS(eps);
       paciente.setNombre(nombreP);
       paciente.setApellido(apellidoP);
       paciente.setTelefono(telefonoP);
       paciente.setCorreo_electronico(correo_electronicoP);
       paciente.setRH(rh);
       
       control.editarPaciente(paci);
       
       response.sendRedirect("verPacientes.jsp");



    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

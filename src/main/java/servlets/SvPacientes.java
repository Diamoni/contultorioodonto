package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import logica.Controladora;
import logica.Paciente;
import logica.Responsable;


@WebServlet(name = "SvPacientes", urlPatterns = {"/SvPacientes"})
public class SvPacientes extends HttpServlet {
    Controladora control= new Controladora();


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      
        
    }

  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Paciente>listaPacientes=control.traerPacientes() ;
        if(listaPacientes ==null){
        listaPacientes= new ArrayList<>();
        }
         

        HttpSession sesion= request.getSession();
        sesion.setAttribute("listaPacientes", listaPacientes);

        response.sendRedirect("verPacientes.jsp");

    }

 
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        //Instanciar datos del responsable
       Responsable respon= new Responsable();
       String documento= request.getParameter("docNum");
       String nombre= request.getParameter("nombreR");
       String apellido= request.getParameter("apellidoR");
       String telefono= request.getParameter("telefono");
       String correo_electronico= request.getParameter("correo_electronico");
       String parentesco= request.getParameter("parentesco");
       String fechanac= request.getParameter("fechanac");
       LocalDate fechaNac= null;
      if (fechanac != null && !fechanac.isEmpty()) {
       fechaNac = LocalDate.parse(fechanac); // espera yyyy-MM-dd
       respon.setFecha_nac(java.sql.Date.valueOf(fechaNac));
} else {
       System.out.println("null");
       respon.setFecha_nac(null); // o manejar según tu lógica
}


        //Instanciar datos del Paciente
       Paciente paci= new Paciente();
       String tieneEps=request.getParameter("eps");
       boolean eps=Boolean.parseBoolean(tieneEps);
       paci.setTiene_EPS(eps);
       String documentoP= request.getParameter("docNumP");
       String nombreP= request.getParameter("nombreP");
       String apellidoP= request.getParameter("apellidoP");
       String telefonoP= request.getParameter("telefonoP");
       String correo_electronicoP= request.getParameter("correo_electronicoP");
       String fechanacP= request.getParameter("fechanacP");
       LocalDate fechaNacP=null;
       if (fechanacP != null && !fechanacP.isEmpty()) {
       fechaNacP=LocalDate.parse(fechanacP);
       paci.setFecha_nac(java.sql.Date.valueOf(fechaNacP));
} else {
       System.out.println("null");
       respon.setFecha_nac(null); // o manejar según tu lógica
}
       String rh= request.getParameter("rh");
   
        control.crearPaciente(documento,nombre,apellido,telefono,correo_electronico,fechanac,parentesco,
         tieneEps,documentoP,nombreP,apellidoP,telefonoP,correo_electronicoP,fechanacP,rh);

       response.sendRedirect("index.jsp");


       


    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}


package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import logica.Controladora;
import logica.Usuario;

@WebServlet(name = "SvEditUsuarios", urlPatterns = {"/SvEditUsuarios"})
public class SvEditUsuarios extends HttpServlet {

    Controladora control= new Controladora();


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

      int id=Integer.parseInt(request.getParameter("id_edit"));
      Usuario usu=control.traerUsuario(id);
      HttpSession misesion=request.getSession();
      misesion.setAttribute("usuEditar", usu);

      response.sendRedirect("editarUsuarios.jsp");


    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       String correo_electronico=request.getParameter("correo_electronico");
       String celular= request.getParameter("celular");
       String contrasenia = request.getParameter("contrasenia");
       String repetContrasenia= request.getParameter("repetContrasenia");
       String rol= request.getParameter("rol");

        Usuario usuario= (Usuario) request.getSession().getAttribute("usuEditar");
        usuario.setCorreo_electronico(correo_electronico);
        usuario.setCelular(celular);
        usuario.setContrasenia(contrasenia);
        usuario.setRepetir_contrasenia(repetContrasenia);
        usuario.setRol(rol);

        control.editarUsuario(usuario);

        response.sendRedirect("verUsuarios.jsp");


    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

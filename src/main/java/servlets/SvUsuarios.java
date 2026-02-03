package servlets;



import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import logica.Controladora;
import logica.Usuario;


@WebServlet(name = "SvUsuarios", urlPatterns = {"/SvUsuarios"})
public class SvUsuarios extends HttpServlet {

Controladora control= new Controladora();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
    }

  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

         List<Usuario>listaUsuarios= new ArrayList<Usuario>();
         listaUsuarios=control.getUsuarios();
         
        HttpSession misesion=request.getSession();
        misesion.setAttribute("listaUsuarios", listaUsuarios);

       response.sendRedirect("verUsuarios.jsp");
       
    }

 
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       /* response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try{
        StringBuilder sb = new StringBuilder();
         String line;
        BufferedReader reader = request.getReader();
        while((line=reader.readLine()) != null){
            sb.append(line);
        }

        Gson gson = new Gson();
        Usuario usu= new Gson().fromJson(sb.toString(),Usuario.class);
        

        EntityManager em = JPAUtil.getEntityManager();

        
            em.getTransaction().begin();
            em.persist(usu);
            em.getTransaction().commit();
            em.close();

            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().print("{\"mensaje\":\"Usuario registrado\"}");
        } catch (Exception e){
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().print("{\"error\":\"" + e.getMessage()+"\"}");
            
        }*/

         //Lógica
       String correo_electronico=request.getParameter("correo_electronico");
       String celular=request.getParameter("celular");
        String contrasenia=request.getParameter("contrasenia");
        String repetir_contra=request.getParameter("repetir_contrasenia");
        String rol=request.getParameter("rol");

       control.crearUsuario(correo_electronico,celular, contrasenia, repetir_contra, rol);
       response.sendRedirect("index.jsp");
    }




     

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

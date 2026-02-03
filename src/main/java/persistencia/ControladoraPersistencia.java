package persistencia;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import logica.Odontologo;
import logica.Paciente;
import logica.Sesion;
import logica.Turno;
import logica.Usuario;
import persistencia.exceptions.NonexistentEntityException;


public class ControladoraPersistencia {

    HorarioJpaController horaJpa=new HorarioJpaController();
    OdontologoJpaController odontoJpa= new OdontologoJpaController();
    PacienteJpaController paciJpa= new PacienteJpaController();
    PersonaJpaController persoJpa= new PersonaJpaController();
    ResponsableJpaController responJpa= new ResponsableJpaController();
    SecretarioJpaController secreJpa= new SecretarioJpaController();
    TurnoJpaController turnJpa= new TurnoJpaController();
    UsuarioJpaController usuJpa= new UsuarioJpaController();
    SesionJpaController sesionJpa= new SesionJpaController();

    public void crearUsuario(Usuario usu) {
        usuJpa.create(usu);

    }

    public List<Usuario> getUsuarios() {
        return usuJpa.findUsuarioEntities();
        
    }

    public void borrarUsuario(int id) {
        try {
            usuJpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public Usuario traerUsuario(int id) {
     return usuJpa.findUsuario(id);
    }

    public void editarUsuario(Usuario usuario) {
        try {
            usuJpa.edit(usuario);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

   public void crearOdontologo(Odontologo odonto) {
   odontoJpa.create(odonto);
    }

    public List<Odontologo> traerOdontologos() {
    return odontoJpa.findOdontologoEntities();
    }

    public void borrarOdontologos(int id) {
        try {
            odontoJpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public Odontologo traerOdontologos(int id) {
     return odontoJpa.findOdontologo(id);
    }

    public void editarOdontologo(Odontologo odonto) {
        try {
            odontoJpa.edit(odonto);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void crearPaciente(Paciente paci) {
     paciJpa.create(paci);
    }

    public void crearTurno(Turno turn) {
    turnJpa.create(turn);

    }

    public List<Turno> traerTurnos() {
    return turnJpa.findTurnoEntities();
    }

    public void buscarOdontologo(int idOdonto) {
    odontoJpa.findOdontologo(idOdonto);
    }

    public void buscarPaciente(int idPaciente) {
     paciJpa.findPaciente(idPaciente);
    }

    public List<Paciente> traerPacientes() {
    return paciJpa.findPacienteEntities();
    }

    public void borrarPaciente(int id) {
        try {
            paciJpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void editarPaciente(Paciente paci) {
        try {
            paciJpa.edit(paci);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Paciente traerPaciente(int id) {
     return paciJpa.findPaciente(id);
    }

    public List<Sesion> traerSesiones() {
    return sesionJpa.findSesionEntities();
    }

    public List<Turno> obtenerTurnosPorOdontologo() {
    return turnJpa.findTurnoEntities();
    }





    


   }
    



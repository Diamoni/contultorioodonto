package logica;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import persistencia.ControladoraPersistencia;


public class Controladora {
    ControladoraPersistencia controlPersis= new ControladoraPersistencia();

     public void crearUsuario(String correo_electronico, String celular, String contrasenia, String repetir_contra, String rol) {
    Usuario usu= new Usuario() ;
    usu.setCorreo_electronico(correo_electronico);
    usu.setCelular(celular);
    usu.setContrasenia(contrasenia);
    usu.setRepetir_contrasenia(repetir_contra);
    usu.setRol(rol);

    controlPersis.crearUsuario(usu);

    }

    public List<Usuario> getUsuarios() {
    return controlPersis.getUsuarios();
  
    }

    public void borrarUsuario(int id) {
      controlPersis.borrarUsuario(id);

    }

    public Usuario traerUsuario(int id) {
     return controlPersis.traerUsuario(id);
    }

    public void editarUsuario(Usuario usuario) {
    controlPersis.editarUsuario(usuario);
    }

    public boolean comprobarIngreso(String usuario, String contrasenia)  {

        boolean ingreso= false;
        List<Usuario>listaUsuarios= new ArrayList<Usuario>();
        listaUsuarios=controlPersis.getUsuarios();
        for(Usuario usu: listaUsuarios){
            if((usu.getCorreo_electronico()!= null && usu.getCorreo_electronico().equals(usuario))||(usu.getCelular()!= null && usu.getCelular().equals(usuario)) ){
                if(usu.getContrasenia().equals(contrasenia)){
                    ingreso=true;
                }   else{
                    ingreso=false;
                }
            }
        }
        return ingreso;
        
    }
    

    public List<Odontologo> traerOdontologos() {
      return controlPersis.traerOdontologos();

    }

    public void borrarOdontologo(int id) {
     controlPersis.borrarOdontologos(id);
    }

    public Odontologo traerOdontologo(int id) {
     return controlPersis.traerOdontologos(id);
    }

    public void editarOdontologo(Odontologo odonto) {
    controlPersis.editarOdontologo(odonto);
    }

   public void crearOdontologo(String cedula, String nombre, String apellido, String fecha, String especialidad, 
           String correo_electronico, String celular, String contrasenia, String repetir_contrasenia, String rol,
           String horaIn, String horaFi) {

   Odontologo odonto= new Odontologo();
    Usuario usu= new Usuario();
    Horario hor= new Horario();
    odonto.setCedula(cedula);
    odonto.setNombre(nombre);
    odonto.setApellido(apellido);
    odonto.setEspecialidad(especialidad);
    // Fecha nacimiento
    LocalDate fechaNac = LocalDate.parse(fecha); // yyyy-MM-dd
    odonto.setFecha_nac(java.sql.Date.valueOf(fechaNac));

    // Horario
    hor.setHorario_inicio(Time.valueOf(LocalTime.parse(horaIn)));
    hor.setHorario_fin(Time.valueOf(LocalTime.parse(horaFi)));

    //Usuario
    usu.setCorreo_electronico(correo_electronico);
    usu.setCelular(celular);
    usu.setContrasenia(contrasenia);
    usu.setRepetir_contrasenia(repetir_contrasenia);
    usu.setRol(rol);

    // Relaciones
    odonto.setUnUsuario(usu);
    odonto.setUnHorario(hor);

    controlPersis.crearOdontologo(odonto);
    }

    public void crearPaciente(String documento, String nombre, String apellido, String telefono, String correo_electronico,
            String fechanac, String parentesco, String tieneEps, String documentoP, String nombreP,
            String apellidoP, String telefonoP, String correo_electronicoP, String fechanacP, String rh) {

        Paciente paci= new Paciente();
       Responsable respo= new Responsable();

       //Datos Responsable
       respo.setCedula(documento);
       respo.setNombre(nombre);
       respo.setApellido(apellido);
       respo.setTelefono(telefono);
       respo.setCorreo_electronico(correo_electronico);
       LocalDate fechaNac=LocalDate.parse(fechanac);
       respo.setFecha_nac(java.sql.Date.valueOf(fechaNac));
       respo.setParentesco(parentesco);

       //Datos Paciente
       paci.setTiene_EPS(true);
       paci.setCedula(documentoP);
       paci.setNombre(nombreP);
       paci.setApellido(apellidoP);
       paci.setTelefono(telefonoP);
       paci.setCorreo_electronico(correo_electronicoP);
       LocalDate fechaNacP= LocalDate.parse(fechanacP);
       paci.setFecha_nac(java.sql.Date.valueOf(fechaNacP));
       paci.setRH(rh);
       paci.setUnResponsable(respo);

       controlPersis.crearPaciente(paci);


    }

    public List<Turno> traerTurnos() {
    return controlPersis.traerTurnos();

    }

    public void crearTurno(String fechaTurno, String horaTurn, String motivoConsul, int idOdonto, int idPaciente) {
        Turno turn= new Turno();
        Odontologo odonto= new Odontologo();
        Paciente paci= new Paciente();

        LocalDate fechaTurn= LocalDate.parse(fechaTurno);
        turn.setFecha_turno(java.sql.Date.valueOf(fechaTurn));
        turn.setHora_turno(Time.valueOf(LocalTime.parse(horaTurn)));
        turn.setMotivo_consulta(motivoConsul);
        odonto.setId_persona(idOdonto);
        paci.setId_persona(idPaciente);
        turn.setOdonto(odonto);
        turn.setPaciente(paci);

        controlPersis.crearTurno(turn);



    }

    public Odontologo buscarOdontologo(int idOdonto) {
    controlPersis.buscarOdontologo(idOdonto);
        return null;
    }

    public Paciente buscarPaciente(int idPaciente) {
    controlPersis.buscarPaciente(idPaciente);
        return null;
    }

    public List<Paciente> traerPacientes() {
    return controlPersis.traerPacientes();
    }

    public void borrarPaciente(int id) {
    controlPersis.borrarPaciente(id);
    }

    public void editarPaciente(Paciente paci) {
    controlPersis.editarPaciente(paci)    ;
    }

    public Paciente traerPaciente(int id) {
    return controlPersis.traerPaciente(id);
    }

    public List<Sesion> traerSesiones() {
    return controlPersis.traerSesiones();
    }

    public List<Turno> obtenerTurnosPorOdontologo(int idOdontologo) {
   return controlPersis.obtenerTurnosPorOdontologo();
    }





    

    

}


    

    

    

    









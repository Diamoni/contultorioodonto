package logica;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;

@Entity
public class Responsable extends Persona{
    private String parentesco;

    @JoinColumn(name="PACIENTE_ID_PERSONA", nullable=false)
    private Paciente paciente;

    public Responsable() {
    }

    public Responsable(String parentesco, Paciente paciente, int id_persona, String cedula, String nombre, String apellido, String telefono, String correo_electronico, java.util.Date fecha_nac) {
        super(id_persona, cedula, nombre, apellido, telefono, correo_electronico, fecha_nac);
        this.parentesco = parentesco;
        this.paciente = paciente;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    
    

   


}

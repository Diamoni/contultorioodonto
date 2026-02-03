package logica;

import java.io.Serializable;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Paciente  extends Persona implements Serializable{
    private boolean tiene_EPS;
    private String RH;
    @OneToOne(optional=false,cascade=CascadeType.ALL)
    @JoinColumn(name="UNRESPONSABLE_ID_PERSONA", nullable=false)
    private Responsable unResponsable;
    @OneToMany(mappedBy="paciente",cascade=CascadeType.ALL)
    private List<Turno> listaTurnos;

    public Paciente() {
    }

    public Paciente(boolean tiene_EPS, String RH, Responsable unResponsable, List<Turno> listaTurnos, int id_persona, String cedula, String nombre, String apellido, String telefono, String correo_electronico, java.util.Date fecha_nac) {
        super(id_persona, cedula, nombre, apellido, telefono, correo_electronico, fecha_nac);
        this.tiene_EPS = tiene_EPS;
        this.RH = RH;
        this.unResponsable = unResponsable;
        this.listaTurnos = listaTurnos;
    }

    public Responsable getUnResponsable() {
        return unResponsable;
    }

    public void setUnResponsable(Responsable unResponsable) {
        this.unResponsable = unResponsable;
    }

 

    public List<Turno> getListaTurnos() {
        return listaTurnos;
    }

    public void setListaTurnos(List<Turno> listaTurnos) {
        this.listaTurnos = listaTurnos;
    }

    public boolean isTiene_EPS() {
        return tiene_EPS;
    }

    public void setTiene_EPS(boolean tiene_EPS) {
        this.tiene_EPS = tiene_EPS;
    }

    public String getRH() {
        return RH;
    }

    public void setRH(String RH) {
        this.RH = RH;
    }


}

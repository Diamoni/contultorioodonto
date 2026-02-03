package logica;

import java.io.Serializable;
import java.sql.Date;
import javax.persistence.Entity;
import javax.persistence.OneToOne;

@Entity
public class Secretario extends Persona implements Serializable {
    private String area;
    @OneToOne
    private Usuario unUsuario;

    public Secretario() {
    }

    public Secretario(String area, Usuario unUsuario, int id_persona, String cedula, String nombre, String apellido, String telefono, String correo_electronico, Date fecha_nac) {
        super(id_persona, cedula, nombre, apellido, telefono, correo_electronico, fecha_nac);
        this.area = area;
        this.unUsuario = unUsuario;
    }

    

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Usuario getUnUsuario() {
        return unUsuario;
    }

    public void setUnUsuario(Usuario unUsuario) {
        this.unUsuario = unUsuario;
    }

    

}

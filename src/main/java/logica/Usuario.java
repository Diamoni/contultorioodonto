package logica;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;


@Entity
public class Usuario implements Serializable {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id_usuario;
    private String correo_electronico;
    private String celular;
    private String contrasenia;
    private String repetir_contrasenia;
    private String rol;
   @OneToMany(mappedBy="usuario", cascade=CascadeType.ALL)
    private List<Sesion>listaSesiones= new ArrayList<>();

    public Usuario() {
    }

    public Usuario(int id_usuario, String correo_electronico, String celular, String contrasenia, String repetir_contrasenia, String rol) {
        this.id_usuario = id_usuario;
        this.correo_electronico = correo_electronico;
        this.celular = celular;
        this.contrasenia = contrasenia;
        this.repetir_contrasenia = repetir_contrasenia;
        this.rol = rol;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getCorreo_electronico() {
        return correo_electronico;
    }

    public void setCorreo_electronico(String correo_electronico) {
        this.correo_electronico = correo_electronico;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getRepetir_contrasenia() {
        return repetir_contrasenia;
    }

    public void setRepetir_contrasenia(String repetir_contrasenia) {
        this.repetir_contrasenia = repetir_contrasenia;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

   

}

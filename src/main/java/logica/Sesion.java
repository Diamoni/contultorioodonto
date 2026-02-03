package logica;

import java.io.Serializable;
import java.sql.Time;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Sesion implements Serializable {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id_sesion;
    private Time hrInicioSesion;
    private Time hrFinSesion;
    @ManyToOne
    @JoinColumn(name="usuario_id")
    private Usuario usuario;

    public Sesion() {
    }

    public Sesion(Long id_sesion, Time hrInicioSesion, Time hrFinSesion, Usuario usuario) {
        this.id_sesion = id_sesion;
        this.hrInicioSesion = hrInicioSesion;
        this.hrFinSesion = hrFinSesion;
        this.usuario = usuario;
    }

   

    public Long getId_sesion() {
        return id_sesion;
    }

    public void setId_sesion(Long id_sesion) {
        this.id_sesion = id_sesion;
    }

    public Time getHrInicioSesion() {
        return hrInicioSesion;
    }

    public void setHrInicioSesion(Time hrInicioSesion) {
        this.hrInicioSesion = hrInicioSesion;
    }

    public Time getHrFinSesion() {
        return hrFinSesion;
    }

    public void setHrFinSesion(Time hrFinSesion) {
        this.hrFinSesion = hrFinSesion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

   

    

}

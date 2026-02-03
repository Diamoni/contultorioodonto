package logica;

import java.io.Serializable;
import java.sql.Time;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Horario implements Serializable {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id_horario;
    @Column(name="horario_inicio")
    private Time horario_inicio;
   @Column(name="horario_fin")
    private Time horario_fin;

    public Horario() {
    }

    public Horario(int id_horario, Time horario_inicio, Time horario_fin) {
        this.id_horario = id_horario;
        this.horario_inicio = horario_inicio;
        this.horario_fin = horario_fin;
    }

    public int getId_horario() {
        return id_horario;
    }

    public void setId_horario(int id_horario) {
        this.id_horario = id_horario;
    }

    public Time getHorario_inicio() {
        return horario_inicio;
    }

    public void setHorario_inicio(Time horario_inicio) {
        this.horario_inicio = horario_inicio;
    }

    public Time getHorario_fin() {
        return horario_fin;
    }

    public void setHorario_fin(Time horario_fin) {
        this.horario_fin = horario_fin;
    }

  

   

  

    

}

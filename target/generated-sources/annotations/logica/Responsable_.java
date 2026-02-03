package logica;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import logica.Paciente;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-01-24T14:40:25")
@StaticMetamodel(Responsable.class)
public class Responsable_ extends Persona_ {

    public static volatile SingularAttribute<Responsable, String> parentesco;
    public static volatile SingularAttribute<Responsable, Paciente> paciente;

}
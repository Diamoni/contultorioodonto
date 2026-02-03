package logica;

import java.sql.Time;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import logica.Usuario;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-01-24T14:40:25")
@StaticMetamodel(Sesion.class)
public class Sesion_ { 

    public static volatile SingularAttribute<Sesion, Long> id_sesion;
    public static volatile SingularAttribute<Sesion, Time> hrInicioSesion;
    public static volatile SingularAttribute<Sesion, Usuario> usuario;
    public static volatile SingularAttribute<Sesion, Time> hrFinSesion;

}
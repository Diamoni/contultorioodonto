package logica;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import logica.Sesion;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-01-24T14:40:25")
@StaticMetamodel(Usuario.class)
public class Usuario_ { 

    public static volatile SingularAttribute<Usuario, String> correo_electronico;
    public static volatile SingularAttribute<Usuario, Integer> id_usuario;
    public static volatile SingularAttribute<Usuario, String> repetir_contrasenia;
    public static volatile SingularAttribute<Usuario, String> celular;
    public static volatile SingularAttribute<Usuario, String> contrasenia;
    public static volatile ListAttribute<Usuario, Sesion> listaSesiones;
    public static volatile SingularAttribute<Usuario, String> rol;

}
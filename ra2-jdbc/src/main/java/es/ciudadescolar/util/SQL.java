package es.ciudadescolar.util;

public class SQL {

    protected static final String RECUPERAALUMNOS = "SELECT expediente, nombre, fecha_nac FROM alumnos";

    protected static final String RECUPERA_ALUMNO_EXP = "SELECT expediente, nombre, fecha_nac FROM alumnos WHERE expediente = ? AND nombre = ?";

    protected static final String ALTA_NUEVO_ALUMNO = "INSERT INTO alumnos(expediente, nombre, fecha_nac) VALUES(?, ?, ?)";
    
    protected static final String CAMBIO_NOMBRE_ALUMNO = "UPDATE alumnos SET nombre =? WHERE expediente =?";

    protected static final String BORRAR = ("DELETE FROM alumos WHERE expediente =?");

}

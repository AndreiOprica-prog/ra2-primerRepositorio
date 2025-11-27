package es.ciudadescolar.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import es.ciudadescolar.instituto.Alumno;

public class DbManager {

    private static final Logger LOG = LoggerFactory.getLogger(DbManager.class);
    private static final String DRIVER = "driver";
    private static final String URL = "url";
    private static final String USUARIO = "usuario";
    private static final String PWD = "password";


    private Connection con = null;

    public DbManager() {

        Properties prop = new Properties();

        try {
            prop.load(new FileInputStream("conexionBD.properties"));

            // regsistramos  driver ()
            Class.forName(prop.getProperty("driver"));
            // con = DriverManager.getConnection("jdbc:mysql://192.168.203.77:3306/dam2_2425", "dam2", "dam2");
            con = DriverManager.getConnection(prop.getProperty(URL), prop.getProperty(USUARIO), prop.getProperty(PWD));
            LOG.debug("Establecida la conexión satisfactoriamente");
        } catch (IOException ex) {
            LOG.error("Imposible cargar propiedades de conexión: " + ex.getMessage());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException ex) {
        }

        // Registramos driver (en versiones actuales no es necesario)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://192.168.203.77:3306/dam2_2425", "dam2", "dam2");
        } catch (ClassNotFoundException e) {
            LOG.error("Registro de driver con error: " + e.getMessage());
        } catch (SQLException e) {
            LOG.error("Imposible establecer conexión con la base de datos: " + e.getMessage());
        }


    }

    public List<Alumno> mostrarAlumnos() {
        List<Alumno> alumnos = null;

        Statement stAlumnos = null;

        ResultSet rstAlumno = null;

        Alumno alumno = new Alumno();

        if (con != null) {
            try {
                stAlumnos = con.createStatement();
                rstAlumno = stAlumnos.executeQuery(SQL.RECUPERAALUMNOS);
                
                if (rstAlumno.next()) {
                    alumnos = new ArrayList<>();
                    do {
                        alumno = new Alumno();
                        alumno.setExpediente(Integer.valueOf(rstAlumno.getInt(1)));
                        alumno.setNombre(rstAlumno.getString(2));

                        Date fecha = rstAlumno.getDate(3);
                        if (fecha != null) {
                            alumno.setFecha_nac(fecha.toLocalDate());
                        }

                        alumnos.add(alumno);

                    } while (rstAlumno.next());
                }

                LOG.debug("Se ha ejecutado correctamente la sentencia SELECT.");
            } catch (SQLException e) {
                LOG.error("Imposible consultar alumnos: " + e.getMessage());
            } finally {
                try {
                    if (rstAlumno != null) {
                        rstAlumno.close();
                    }
                    
                    if (stAlumnos != null) {
                        stAlumnos.close();
                    }
                } catch (SQLException e) {
                    LOG.error("Error durante el cierre de la conexión: " + e.getMessage());
                }
            }
        }
        
        return alumnos;
    }

    public boolean cerrarBd() {
        if (con != null) {
            try {
                con.close();
                LOG.debug("Conexión creada satisfactoriamente.");
            } catch (SQLException ex) {
                LOG.error("Error creando la conexión: " + ex.getMessage());
            }
        }
        return true;
    }

    public Alumno getAlumnoPrExpYNombre(int exped, String nombre) {

        Alumno al = null;
        PreparedStatement pstAlumno = null;
        ResultSet rstAlumno = null;
        // Al realizar la búsqueda por clave primaria, o me devuelve uno o ninguno (nunca varios)
        try {
            pstAlumno = con.prepareStatement(SQL.RECUPERA_ALUMNO_EXP);
            pstAlumno.setInt(1, exped);
            pstAlumno.setString(2, nombre);

            rstAlumno = pstAlumno.executeQuery();

            if (rstAlumno.next()) {
                al = new Alumno(rstAlumno.getInt(1), rstAlumno.getString(2), rstAlumno.getDate(3));
                LOG.debug("REcuperado alumno con expediente " + exped + " y nombre " + nombre);
            } 

        } catch (SQLException e) {
            LOG.error("Error durante la consulta parametrizada: " + e.getMessage());
        } finally {

            try {
                    if (rstAlumno != null) {
                        rstAlumno.close();
                        LOG.debug("Se ha cerrado correctamente el ResultSet.");
                    }

                    if (pstAlumno != null) {
                        pstAlumno.close();
                        LOG.debug("Se ha cerrado correctamente el Statement.");
                    }
                } catch (SQLException e) {
                    LOG.error("Error durante el cierre de la conexión: " + e.getMessage());
                }

        }

        return al;

    }

}

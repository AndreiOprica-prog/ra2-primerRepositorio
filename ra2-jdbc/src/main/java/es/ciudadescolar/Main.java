package es.ciudadescolar;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import es.ciudadescolar.instituto.Alumno;
import es.ciudadescolar.util.DbManager;

public class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        
        DbManager manager = new DbManager();

        List<Alumno> listaAlumnos = manager.mostrarAlumnos();

        if (listaAlumnos != null) {
            for (Alumno a: listaAlumnos) {
                System.out.println(a);
            }            
        }

        Alumno albuscado = manager.getAlumnoPrExpYNombre(1009, "paco");
        if (albuscado != null) {
            LOG.info("Alumno localizado: " + albuscado);
        } else {
            LOG.warn("Alumno buscado no encontrado.");
        }

        Alumno alumnoNuevo = new Alumno(3004, "David", Date.valueOf(LocalDate.of(2001, 10, 23)));
        if (!manager.altaAlumno(alumnoNuevo)) {
            LOG.error("No se ha podido agregar el alumno.");
        }

        Alumno alumnoX = new Alumno(3, "Francisco", Date.valueOf(LocalDate.of(2001, 10, 23)));
        alumnoX.setNombre("Borja");
        manager.modificarNombreDeAlumno(alumnoX);


        manager.cerrarBd();
    }
}
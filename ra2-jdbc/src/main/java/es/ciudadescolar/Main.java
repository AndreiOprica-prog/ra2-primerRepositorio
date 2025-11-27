package es.ciudadescolar;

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


        manager.cerrarBd();
    }
}
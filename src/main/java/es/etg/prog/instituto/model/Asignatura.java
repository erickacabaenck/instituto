package es.etg.prog.instituto.model;

public class Asignatura {

    private int id;
    private String nombre;        // nombre asignatura,
    private String nombreAlumno;  // FK 

    public Asignatura(int id, String nombre, String nombreAlumno) {
        this.id = id;
        this.nombre = nombre;
        this.nombreAlumno = nombreAlumno;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNombreAlumno() {
        return nombreAlumno;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + nombreAlumno + ")";
    }
}

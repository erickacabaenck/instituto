package es.etg.prog.instituto.dao;

import java.util.ArrayList;
import java.util.List;

import es.etg.prog.instituto.model.Alumno;
import es.etg.prog.instituto.model.Asignatura;

public class InstitutoMockDAOImp implements InstitutoDAO {

    private List<Alumno> alumnos = new ArrayList<>();
    private List<Asignatura> asignaturas = new ArrayList<>();

    // -------- ALUMNO --------
    @Override
    public void crearTablaAlumno() {
        // En mock no hace nada
    }

    @Override
    public int insertarAlumno(Alumno alumno) {
        alumnos.add(alumno);
        return 1;
    }

    @Override
    public int actualizarAlumno(Alumno alumnoActualizado) {
        for (int i = 0; i < alumnos.size(); i++) {
            if (alumnos.get(i).getNombre().equals(alumnoActualizado.getNombre())) {
                alumnos.set(i, alumnoActualizado);
                return 1;
            }
        }
        return 0;
    }

    @Override
    public List<Alumno> listarAlumnos() {
        return alumnos;
    }

    // -------- ASIGNATURA --------
    @Override
    public void crearTablaAsignatura() {
        // En mock no hace nada
    }

    @Override
    public int insertarAsignatura(Asignatura asignatura) {
        asignaturas.add(asignatura);
        return 1;
    }

    @Override
    public int actualizarAsignatura(Asignatura asignaturaActualizada) {
        for (int i = 0; i < asignaturas.size(); i++) {
            if (asignaturas.get(i).getId() == asignaturaActualizada.getId()) {
                asignaturas.set(i, asignaturaActualizada);
                return 1;
            }
        }
        return 0;
    }

    @Override
    public List<Asignatura> listarAsignaturas() {
        return asignaturas;
    }

    // -------- JOIN --------
    @Override
    public List<String> listarAlumnosConAsignaturas() {
        List<String> resultado = new ArrayList<>();

        for (Alumno a : alumnos) {
            for (Asignatura as : asignaturas) {
                if (as.getNombreAlumno().equals(a.getNombre())) {
                    resultado.add(a.getNombre() + " " + a.getApellido()
                            + " → " + as.getNombre());
                }
            }
        }
        return resultado;
    }

    // -------- CONSULTA CON PARÁMETRO --------
    @Override
    public List<Asignatura> buscarAsignaturasDeAlumno(String nombreAlumno) {
        List<Asignatura> resultado = new ArrayList<>();

        for (Asignatura as : asignaturas) {
            if (as.getNombreAlumno().equals(nombreAlumno)) {
                resultado.add(as);
            }
        }
        return resultado;
    }
}

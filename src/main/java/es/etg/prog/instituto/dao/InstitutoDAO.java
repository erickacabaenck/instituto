package es.etg.prog.instituto.dao;

import java.sql.SQLException;
import java.util.List;

import es.etg.prog.instituto.model.Alumno;
import es.etg.prog.instituto.model.Asignatura;

public interface InstitutoDAO {

    // -------- TABLA ALUMNO --------
    void crearTablaAlumno() throws Exception;

    int insertarAlumno(Alumno alumno) throws SQLException;

    int actualizarAlumno(Alumno alumno) throws SQLException;

    List<Alumno> listarAlumnos() throws SQLException;


    // -------- TABLA ASIGNATURA --------
    void crearTablaAsignatura() throws Exception;

    int insertarAsignatura(Asignatura asignatura) throws SQLException;

    int actualizarAsignatura(Asignatura asignatura) throws SQLException;

    List<Asignatura> listarAsignaturas() throws SQLException;


    // -------- CONSULTAS --------
    // g) listar registros relacionados (JOIN)
    List<String> listarAlumnosConAsignaturas() throws Exception;

    // h) consulta con parámetro
    List<Asignatura> buscarAsignaturasDeAlumno(String nombreAlumno) throws Exception;
}

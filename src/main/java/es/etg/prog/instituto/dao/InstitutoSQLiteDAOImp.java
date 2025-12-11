package es.etg.prog.instituto.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import es.etg.prog.instituto.model.Alumno;
import es.etg.prog.instituto.model.Asignatura;

public class InstitutoSQLiteDAOImp implements InstitutoDAO {

    private Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:mybasedatos.db");
    }

    // ======================= ALUMNO =======================

    @Override
    public void crearTablaAlumno() throws Exception {
        String sql = """
            CREATE TABLE IF NOT EXISTS alumno (
                nombre  TEXT PRIMARY KEY,
                apellido TEXT,
                edad     INTEGER
            );
        """;

        try (Connection conn = connect(); Statement st = conn.createStatement()) {
            st.execute(sql);
        }
    }

    @Override
    public int insertarAlumno(Alumno a) throws SQLException {
        String sql = "INSERT INTO alumno VALUES (?,?,?)";

        try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellido());
            ps.setInt(3, a.getEdad());
            return ps.executeUpdate();
        }
    }

    @Override
    public int actualizarAlumno(Alumno a) throws SQLException {
        String sql = "UPDATE alumno SET apellido=?, edad=? WHERE nombre=?";

        try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getApellido());
            ps.setInt(2, a.getEdad());
            ps.setString(3, a.getNombre());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Alumno> listarAlumnos() throws SQLException {
        List<Alumno> lista = new ArrayList<>();
        String sql = "SELECT * FROM alumno";

        try (Connection conn = connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Alumno(
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getInt("edad")
                ));
            }
        }
        return lista;
    }

    // ======================= ASIGNATURA =======================

    @Override
    public void crearTablaAsignatura() throws Exception {
        String sql = """
            CREATE TABLE IF NOT EXISTS asignatura (
                id           INTEGER PRIMARY KEY,
                nombre       TEXT,
                nombreAlumno TEXT,
                FOREIGN KEY(nombreAlumno) REFERENCES alumno(nombre)
            );
        """;

        try (Connection conn = connect(); Statement st = conn.createStatement()) {
            st.execute(sql);
        }
    }

    @Override
    public int insertarAsignatura(Asignatura a) throws SQLException {
        String sql = "INSERT INTO asignatura VALUES (?,?,?)";

        try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getId());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getNombreAlumno());
            return ps.executeUpdate();
        }
    }

    @Override
    public int actualizarAsignatura(Asignatura a) throws SQLException {
        String sql = "UPDATE asignatura SET nombre=?, nombreAlumno=? WHERE id=?";

        try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getNombreAlumno());
            ps.setInt(3, a.getId());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Asignatura> listarAsignaturas() throws SQLException {
        List<Asignatura> lista = new ArrayList<>();
        String sql = "SELECT * FROM asignatura";

        try (Connection conn = connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Asignatura(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("nombreAlumno")
                ));
            }
        }
        return lista;
    }

    // ======================= JOIN =======================

    @Override
    public List<String> listarAlumnosConAsignaturas() throws Exception {
        List<String> lista = new ArrayList<>();
        String sql = """
            SELECT alumno.nombre, alumno.apellido, asignatura.nombre AS asignatura
            FROM alumno
            LEFT JOIN asignatura ON alumno.nombre = asignatura.nombreAlumno
        """;

        try (Connection conn = connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(
                    rs.getString("nombre") + " " +
                    rs.getString("apellido") + " → " +
                    rs.getString("asignatura")
                );
            }
        }

        return lista;
    }

    // ======================= CONSULTA PARÁMETRO =======================

    @Override
    public List<Asignatura> buscarAsignaturasDeAlumno(String nombreAlumno) throws Exception {
        List<Asignatura> lista = new ArrayList<>();
        String sql = "SELECT * FROM asignatura WHERE nombreAlumno=?";

        try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreAlumno);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Asignatura(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("nombreAlumno")
                ));
            }
        }

        return lista;
    }
}

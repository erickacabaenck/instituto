package es.etg.prog.instituto;

import java.util.List;
import java.util.Scanner;

import es.etg.prog.instituto.dao.InstitutoDAO;
import es.etg.prog.instituto.dao.InstitutoDAOFactory;
import es.etg.prog.instituto.dao.Modo;
import es.etg.prog.instituto.model.Alumno;
import es.etg.prog.instituto.model.Asignatura;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // -------- MENÚ 1: TIPO DE CONEXIÓN --------
            System.out.println("=== MENÚ TIPO DE CONEXIÓN ===");
            System.out.println("1. Mock");
            System.out.println("2. SQLite");
            System.out.println("3. Oracle (simulado)");
            System.out.print("Elige opción: ");
            int opcionConexion = Integer.parseInt(sc.nextLine());

            Modo modo = switch (opcionConexion) {
                case 1 -> Modo.MOCK;
                case 2 -> Modo.SQLITE;
                case 3 -> Modo.ORACLE;
                default -> Modo.MOCK;
            };

            InstitutoDAO dao = InstitutoDAOFactory.obtenerDAO(modo);

            // Crear tablas por si no existen
            dao.crearTablaAlumno();
            dao.crearTablaAsignatura();

            // -------- MENÚ 2: OPERACIONES --------
            int op;
            do {
                System.out.println("\n=== MENÚ OPERACIONES ===");
                System.out.println("1. Crear tablas (otra vez)");
                System.out.println("2. Insertar en tabla alumno");
                System.out.println("3. Insertar en tabla asignatura");
                System.out.println("4. Actualizar alumno");
                System.out.println("5. Actualizar asignatura");
                System.out.println("6. Listar todos los alumnos");
                System.out.println("7. Listar alumnos con asignaturas (JOIN)");
                System.out.println("8. Buscar asignaturas de un alumno");
                System.out.println("0. Salir");
                System.out.print("Opción: ");
                op = Integer.parseInt(sc.nextLine());

                switch (op) {
                    case 1 -> {
                        dao.crearTablaAlumno();
                        dao.crearTablaAsignatura();
                        System.out.println("Tablas creadas / verificadas.");
                    }
                    case 2 -> {
                        System.out.print("Nombre alumno: ");
                        String nombre = sc.nextLine();
                        System.out.print("Apellido: ");
                        String apellido = sc.nextLine();
                        System.out.print("Edad: ");
                        int edad = Integer.parseInt(sc.nextLine());
                        dao.insertarAlumno(new Alumno(nombre, apellido, edad));
                        System.out.println("Alumno insertado.");
                    }
                    case 3 -> {
                        System.out.print("ID asignatura: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nombre asignatura: ");
                        String nomAsig = sc.nextLine();
                        System.out.print("Nombre alumno (FK): ");
                        String nomAlu = sc.nextLine();
                        dao.insertarAsignatura(new Asignatura(id, nomAsig, nomAlu));
                        System.out.println("Asignatura insertada.");
                    }
                    case 4 -> {
                        System.out.print("Nombre del alumno a actualizar: ");
                        String nombre = sc.nextLine();
                        System.out.print("Nuevo apellido: ");
                        String apellido = sc.nextLine();
                        System.out.print("Nueva edad: ");
                        int edad = Integer.parseInt(sc.nextLine());
                        dao.actualizarAlumno(new Alumno(nombre, apellido, edad));
                        System.out.println("Alumno actualizado.");
                    }
                    case 5 -> {
                        System.out.print("ID de asignatura a actualizar: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nuevo nombre asignatura: ");
                        String nomAsig = sc.nextLine();
                        System.out.print("Nuevo nombre alumno (FK): ");
                        String nomAlu = sc.nextLine();
                        dao.actualizarAsignatura(new Asignatura(id, nomAsig, nomAlu));
                        System.out.println("Asignatura actualizada.");
                    }
                    case 6 -> {
                        List<Alumno> alumnos = dao.listarAlumnos();
                        System.out.println("--- ALUMNOS ---");
                        alumnos.forEach(System.out::println);
                    }
                    case 7 -> {
                        List<String> lista = dao.listarAlumnosConAsignaturas();
                        System.out.println("--- ALUMNOS CON ASIGNATURAS ---");
                        lista.forEach(System.out::println);
                    }
                    case 8 -> {
                        System.out.print("Nombre del alumno: ");
                        String nombre = sc.nextLine();
                        List<Asignatura> asigs = dao.buscarAsignaturasDeAlumno(nombre);
                        System.out.println("--- ASIGNATURAS DE " + nombre + " ---");
                        asigs.forEach(System.out::println);
                    }
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción no válida.");
                }

            } while (op != 0);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}

package es.etg.prog.instituto.dao;

public class InstitutoDAOFactory {

    public static InstitutoDAO obtenerDAO(Modo modo) {
        return switch (modo) {
            case MOCK   -> new InstitutoMockDAOImp();
            case SQLITE -> new InstitutoSQLiteDAOImp();
            case ORACLE -> new InstitutoMockDAOImp(); // o lanzar excepción si quieres
        };
    }
}

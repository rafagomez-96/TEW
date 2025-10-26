package es.tew.persistence.Utils;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

/**
 * Clase de utilidad para la gestión de conexiones a la base de datos.
 * Proporciona métodos para ejecutar operaciones SQL con manejo automático de conexiones.
 */
public class DBHelper {

    // Configuración de la base de datos
    public static final String DB_DRIVER = "org.hsqldb.jdbc.JDBCDriver";
    public static final String DB_URL = "jdbc:hsqldb:hsql://localhost/teamworkDB";
    public static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";

    static {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Could not load JDBC driver", e);
        }
    }

    @FunctionalInterface
    public interface SQLFunction<T, R> {
        R apply(T t) throws SQLException;
    }

    /**
     * Ejecuta una operación SQL que devuelve un valor, gestionando automáticamente la conexión.
     * @param action La operación SQL a ejecutar.
     * @return El valor devuelto por la operación SQL.
     */
    public static <R> R executeQuery(SQLFunction<Connection, R> action) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            return action.apply(con);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    /**
     * Ejecuta una operación SQL que no devuelve valor, gestionando automáticamente la conexión.
     * Es necesario hacer un return null en la acción proporcionada.
     * @param action La operación SQL a ejecutar.
     */
    public static void execute(SQLFunction<Connection, Void> action) {
        executeQuery(conn -> {
            action.apply(conn);
            return null;
        });
    }
}
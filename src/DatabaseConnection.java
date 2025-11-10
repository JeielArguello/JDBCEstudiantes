import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase para gestionar la conexión a la base de datos SQLite
 * Esta clase implementa el patrón Singleton para garantizar una única conexión
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:estudiantes.db";
    private static Connection connection = null;

    /**
     * Constructor privado para prevenir instanciación
     */
    private DatabaseConnection() {
    }

    /**
     * Obtiene la conexión a la base de datos
     * Si no existe, la crea automáticamente
     * 
     * @return Connection objeto de conexión a la base de datos
     * @throws SQLException si hay un error al conectar
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Cargar el driver de SQLite
                Class.forName("org.sqlite.JDBC");
                // Establecer la conexión
                connection = DriverManager.getConnection(URL);
                System.out.println("Conexión exitosa a la base de datos SQLite");
                // Crear la tabla si no existe
                createTableIfNotExists();
            } catch (ClassNotFoundException e) {
                System.err.println("Error: No se encontró el driver JDBC de SQLite");
                throw new SQLException("Driver no encontrado", e);
            }
        }
        return connection;
    }

    /**
     * Crea la tabla de estudiantes si no existe
     */
    private static void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS estudiantes (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                     "nombre TEXT NOT NULL, " +
                     "apellido TEXT NOT NULL, " +
                     "edad INTEGER NOT NULL, " +
                     "carrera TEXT NOT NULL" +
                     ")";
        
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabla 'estudiantes' verificada/creada correctamente");
        }
    }

    /**
     * Cierra la conexión a la base de datos
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión cerrada exitosamente");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}

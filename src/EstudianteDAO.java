import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) para la entidad Estudiante
 * Esta clase encapsula todas las operaciones CRUD sobre la tabla estudiantes
 */
public class EstudianteDAO {

    /**
     * CREATE - Insertar un nuevo estudiante en la base de datos
     * 
     * @param estudiante objeto Estudiante a insertar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean crear(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (nombre, apellido, edad, carrera) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Establecer los parámetros del PreparedStatement
            pstmt.setString(1, estudiante.getNombre());
            pstmt.setString(2, estudiante.getApellido());
            pstmt.setInt(3, estudiante.getEdad());
            pstmt.setString(4, estudiante.getCarrera());
            
            // Ejecutar la inserción
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                System.out.println("✓ Estudiante creado exitosamente");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error al crear estudiante: " + e.getMessage());
        }
        return false;
    }

    /**
     * READ - Obtener todos los estudiantes de la base de datos
     * 
     * @return Lista de todos los estudiantes
     */
    public List<Estudiante> obtenerTodos() {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes ORDER BY id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            // Iterar sobre los resultados y crear objetos Estudiante
            while (rs.next()) {
                Estudiante estudiante = new Estudiante(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getInt("edad"),
                    rs.getString("carrera")
                );
                estudiantes.add(estudiante);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener estudiantes: " + e.getMessage());
        }
        
        return estudiantes;
    }

    /**
     * READ - Obtener un estudiante por su ID
     * 
     * @param id identificador del estudiante
     * @return objeto Estudiante si se encuentra, null en caso contrario
     */
    public Estudiante obtenerPorId(int id) {
        String sql = "SELECT * FROM estudiantes WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Estudiante(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getInt("edad"),
                    rs.getString("carrera")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener estudiante: " + e.getMessage());
        }
        
        return null;
    }

    /**
     * UPDATE - Actualizar los datos de un estudiante existente
     * 
     * @param estudiante objeto con los datos actualizados (debe tener ID)
     * @return true si se actualizó correctamente, false en caso contrario
     */
    public boolean actualizar(Estudiante estudiante) {
        String sql = "UPDATE estudiantes SET nombre = ?, apellido = ?, edad = ?, carrera = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, estudiante.getNombre());
            pstmt.setString(2, estudiante.getApellido());
            pstmt.setInt(3, estudiante.getEdad());
            pstmt.setString(4, estudiante.getCarrera());
            pstmt.setInt(5, estudiante.getId());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                System.out.println("✓ Estudiante actualizado exitosamente");
                return true;
            } else {
                System.out.println("✗ No se encontró estudiante con ID: " + estudiante.getId());
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar estudiante: " + e.getMessage());
        }
        return false;
    }

    /**
     * DELETE - Eliminar un estudiante por su ID
     * 
     * @param id identificador del estudiante a eliminar
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                System.out.println("✓ Estudiante eliminado exitosamente");
                return true;
            } else {
                System.out.println("✗ No se encontró estudiante con ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error al eliminar estudiante: " + e.getMessage());
        }
        return false;
    }

    /**
     * Método adicional para contar el total de estudiantes
     * 
     * @return número total de estudiantes en la base de datos
     */
    public int contarEstudiantes() {
        String sql = "SELECT COUNT(*) as total FROM estudiantes";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.err.println("Error al contar estudiantes: " + e.getMessage());
        }
        
        return 0;
    }
}

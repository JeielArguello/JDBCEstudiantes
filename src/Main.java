import java.util.List;
import java.util.Scanner;

/**
 * Clase principal con menú interactivo para demostrar operaciones CRUD
 * Este es un proyecto académico para enseñar Java + JDBC + SQLite
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EstudianteDAO estudianteDAO = new EstudianteDAO();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE GESTIÓN DE ESTUDIANTES        ║");
        System.out.println("║  Java + JDBC + SQLite                      ║");
        System.out.println("║  Proyecto Académico - Demo CRUD            ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println();

        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    crearEstudiante();
                    break;
                case 2:
                    listarEstudiantes();
                    break;
                case 3:
                    buscarEstudiante();
                    break;
                case 4:
                    actualizarEstudiante();
                    break;
                case 5:
                    eliminarEstudiante();
                    break;
                case 6:
                    mostrarEstadisticas();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("\n¡Gracias por usar el sistema! Hasta pronto.");
                    break;
                default:
                    System.out.println("\n✗ Opción inválida. Por favor, intente de nuevo.");
            }

            if (continuar) {
                pausar();
            }
        }

        // Cerrar recursos
        scanner.close();
        DatabaseConnection.closeConnection();
    }

    /**
     * Muestra el menú principal de opciones
     */
    private static void mostrarMenu() {
        System.out.println("\n" + "=".repeat(45));
        System.out.println("              MENÚ PRINCIPAL");
        System.out.println("=".repeat(45));
        System.out.println("1. Crear nuevo estudiante (CREATE)");
        System.out.println("2. Listar todos los estudiantes (READ)");
        System.out.println("3. Buscar estudiante por ID (READ)");
        System.out.println("4. Actualizar estudiante (UPDATE)");
        System.out.println("5. Eliminar estudiante (DELETE)");
        System.out.println("6. Mostrar estadísticas");
        System.out.println("0. Salir");
        System.out.println("=".repeat(45));
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Lee la opción del usuario
     */
    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Lee un número entero de forma segura con validación
     * Muestra mensajes educativos cuando el usuario ingresa datos inválidos
     * 
     * @param mensaje prompt a mostrar al usuario
     * @return el número entero ingresado o -1 si el usuario cancela
     */
    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("✗ Error: Debe ingresar un número entero válido.");
                System.out.print("¿Desea intentar nuevamente? (s/n): ");
                String respuesta = scanner.nextLine();
                if (!respuesta.equalsIgnoreCase("s")) {
                    return -1; // Cancelar operación
                }
            }
        }
    }

    /**
     * Lee un número entero opcional (permite Enter para mantener valor actual)
     * 
     * @param mensaje prompt a mostrar al usuario
     * @param valorActual valor por defecto si el usuario presiona Enter
     * @return el número ingresado o el valor actual
     */
    private static int leerEnteroOpcional(String mensaje, int valorActual) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine();
                if (input.isEmpty()) {
                    return valorActual;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("✗ Error: Debe ingresar un número entero válido o presionar Enter.");
                System.out.print("¿Desea intentar nuevamente? (s/n): ");
                String respuesta = scanner.nextLine();
                if (!respuesta.equalsIgnoreCase("s")) {
                    return valorActual; // Mantener valor actual
                }
            }
        }
    }

    /**
     * CREATE - Crea un nuevo estudiante
     */
    private static void crearEstudiante() {
        System.out.println("\n--- CREAR NUEVO ESTUDIANTE ---");
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        
        int edad = leerEntero("Edad: ");
        if (edad == -1) {
            System.out.println("Operación cancelada.");
            return;
        }
        
        System.out.print("Carrera: ");
        String carrera = scanner.nextLine();
        
        Estudiante estudiante = new Estudiante(nombre, apellido, edad, carrera);
        estudianteDAO.crear(estudiante);
    }

    /**
     * READ - Lista todos los estudiantes
     */
    private static void listarEstudiantes() {
        System.out.println("\n--- LISTADO DE ESTUDIANTES ---");
        List<Estudiante> estudiantes = estudianteDAO.obtenerTodos();
        
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados en la base de datos.");
        } else {
            System.out.println("\nTotal de estudiantes: " + estudiantes.size());
            System.out.println("-".repeat(80));
            for (Estudiante e : estudiantes) {
                System.out.println(e);
            }
            System.out.println("-".repeat(80));
        }
    }

    /**
     * READ - Busca un estudiante por ID
     */
    private static void buscarEstudiante() {
        System.out.println("\n--- BUSCAR ESTUDIANTE ---");
        int id = leerEntero("Ingrese el ID del estudiante: ");

        // Validar si el usuario canceló la operación
        if (id == -1) {
            System.out.println("Operación cancelada.");
            return;
        }
        
        Estudiante estudiante = estudianteDAO.obtenerPorId(id);
        
        if (estudiante != null) {
            System.out.println("\nEstudiante encontrado:");
            System.out.println(estudiante);
        } else {
            System.out.println("✗ No se encontró estudiante con ID: " + id);
        }
    }

    /**
     * UPDATE - Actualiza los datos de un estudiante
     */
    private static void actualizarEstudiante() {
        System.out.println("\n--- ACTUALIZAR ESTUDIANTE ---");
        int id = leerEntero("Ingrese el ID del estudiante a actualizar: ");
        
        if (id == -1) {
            System.out.println("Operación cancelada.");
            return;
        }
        
        Estudiante estudianteExistente = estudianteDAO.obtenerPorId(id);
        
        if (estudianteExistente == null) {
            System.out.println("✗ No se encontró estudiante con ID: " + id);
            return;
        }
        
        System.out.println("Estudiante actual: " + estudianteExistente);
        System.out.println("\nIngrese los nuevos datos (Enter para mantener el actual):");
        
        System.out.print("Nombre [" + estudianteExistente.getNombre() + "]: ");
        String nombre = scanner.nextLine();
        if (nombre.isEmpty()) nombre = estudianteExistente.getNombre();
        
        System.out.print("Apellido [" + estudianteExistente.getApellido() + "]: ");
        String apellido = scanner.nextLine();
        if (apellido.isEmpty()) apellido = estudianteExistente.getApellido();
        
        int edad = leerEnteroOpcional("Edad [" + estudianteExistente.getEdad() + "]: ", estudianteExistente.getEdad());
        
        System.out.print("Carrera [" + estudianteExistente.getCarrera() + "]: ");
        String carrera = scanner.nextLine();
        if (carrera.isEmpty()) carrera = estudianteExistente.getCarrera();
        
        Estudiante estudianteActualizado = new Estudiante(id, nombre, apellido, edad, carrera);
        estudianteDAO.actualizar(estudianteActualizado);
    }

    /**
     * DELETE - Elimina un estudiante
     */
    private static void eliminarEstudiante() {
        System.out.println("\n--- ELIMINAR ESTUDIANTE ---");
        int id = leerEntero("Ingrese el ID del estudiante a eliminar: ");
        
        if (id == -1) {
            System.out.println("Operación cancelada.");
            return;
        }
        
        Estudiante estudiante = estudianteDAO.obtenerPorId(id);
        
        if (estudiante != null) {
            System.out.println("Estudiante a eliminar: " + estudiante);
            System.out.print("¿Está seguro? (s/n): ");
            String confirmacion = scanner.nextLine();
            
            if (confirmacion.equalsIgnoreCase("s")) {
                estudianteDAO.eliminar(id);
            } else {
                System.out.println("Operación cancelada.");
            }
        } else {
            System.out.println("✗ No se encontró estudiante con ID: " + id);
        }
    }

    /**
     * Muestra estadísticas de la base de datos
     */
    private static void mostrarEstadisticas() {
        System.out.println("\n--- ESTADÍSTICAS ---");
        int total = estudianteDAO.contarEstudiantes();
        System.out.println("Total de estudiantes registrados: " + total);
    }

    /**
     * Pausa la ejecución hasta que el usuario presione Enter
     */
    private static void pausar() {
        System.out.print("\nPresione Enter para continuar...");
        scanner.nextLine();
    }
}

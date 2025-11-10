/**
 * Clase modelo que representa un Estudiante
 * Esta clase es un POJO (Plain Old Java Object) que encapsula los datos de un estudiante
 */
public class Estudiante {
    private int id;
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;

    /**
     * Constructor vacío
     */
    public Estudiante() {
    }

    /**
     * Constructor con parámetros (sin ID, usado para inserción)
     */
    public Estudiante(String nombre, String apellido, int edad, String carrera) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.carrera = carrera;
    }

    /**
     * Constructor completo (con ID, usado cuando se recupera de la BD)
     */
    public Estudiante(int id, String nombre, String apellido, int edad, String carrera) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.carrera = carrera;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    /**
     * Representación en String del objeto Estudiante
     */
    @Override
    public String toString() {
        return String.format("ID: %d | Nombre: %s %s | Edad: %d | Carrera: %s",
                id, nombre, apellido, edad, carrera);
    }
}

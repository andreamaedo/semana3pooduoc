package models;

/**
 * Clase base que representa a una Persona, conteniendo sus datos fundamentales.
 * Esta clase será extendida por Empleado, cumpliendo con el principio de herencia.
 */
public class Persona {

    private String nombre;
    private int edad;
    private String correoElectronico;
    private int telefono;

    /**
     * Constructor de la clase Persona.
     */
    public Persona(String nombre, int edad, String correoElectronico, int telefono) {
        this.nombre = nombre;
        this.edad = edad;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public int getTelefono() {
        return telefono;
    }

    // Método que muestra los datos básicos por consola
    public void mostrarDatosBasicos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Correo electronico: " + correoElectronico);
        System.out.println("Telefono: " + telefono);
    }
}
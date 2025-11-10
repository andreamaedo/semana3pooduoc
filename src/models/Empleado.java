package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un Empleado en el sistema.
 * Extiende de Persona para heredar los atributos básicos.
 */
public class Empleado extends Persona {

    // Atributo específico de Empleado (Composición)
    private List<Direccion> direccion;

    /**
     * Constructor de Empleado. Llama al constructor de la clase padre (Persona)
     * y luego inicializa los atributos propios (direcciones).
     */
    public Empleado(String nombre, int edad, String correoElectronico, int telefono) {
        // Llamada al constructor de Persona (clase padre)
        super(nombre, edad, correoElectronico, telefono);
        this.direccion = new ArrayList<>();
    }

    /**
     * Agrega una dirección a la lista de direcciones del empleado.
     */
    public void agregarDireccion(Direccion dir) {
        this.direccion.add(dir);
    }

    /**
     * Muestra todos los datos del empleado por consola, incluyendo los datos heredados.
     */
    public void mostrarDatos(){
        System.out.println("--- Datos del Empleado ---");
        // Muestra datos de la clase padre
        super.mostrarDatosBasicos();

        // Muestra datos propios
        System.out.println("Direcciones Registradas (" + direccion.size() + "):");
        if (direccion.isEmpty()) {
            System.out.println("  (No tiene direcciones)");
        } else {
            for (Direccion dir : direccion) {
                System.out.println("  - " + dir);
            }
        }
    }

    /**
     * Retorna una representación en String del Empleado.
     */
    @Override
    public String toString(){
        return "Empleado[nombre=" + getNombre() + ", edad=" + getEdad() + ", email=" + getCorreoElectronico() + ", direcciones=" + direccion.size() + "]";
    }

    public List<Direccion> getDireccion() {
        return direccion;
    }
}
package Repositorio;

import models.Empleado;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que simula el acceso a datos (similar a una base de datos) para Empleados.
 */
public class EmpleadoRepositorio {
    // Usamos una lista para simular el almacenamiento de datos
    private final List<Empleado> empleados = new ArrayList<>();

    public EmpleadoRepositorio() {
        // Constructor vacío
    }

    /**
     * Guarda un empleado en la "base de datos".
     * @param empleado El empleado a guardar.
     */
    public void guardar(Empleado empleado) {
        empleados.add(empleado);
        System.out.println(" [Repositorio] Empleado '" + empleado.getNombre() + "' guardado.");
    }

    /**
     * Lista todos los empleados guardados.
     * @return Una lista de empleados.
     */
    public List<Empleado> listar() {
        return new ArrayList<>(empleados); // Devolvemos una copia para proteger la lista interna
    }
}
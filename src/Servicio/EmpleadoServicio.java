package Servicio;

import Repositorio.EmpleadoRepositorio;
import models.Empleado;
import util.Validador;
import java.util.List;

/**
 * Clase que contiene la lógica de negocio y se comunica con el Repositorio.
 * Se encarga de validar los datos del Empleado antes de guardarlos.
 */
public class EmpleadoServicio {
    private final EmpleadoRepositorio repositorio;

    /**
     * Constructor que inicializa el servicio con una instancia de EmpleadoRepositorio.
     * @param repositorio Instancia del repositorio a usar.
     */
    public EmpleadoServicio(EmpleadoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Guarda una instancia de Empleado después de validar su edad.
     * Si la edad no es válida, lanza una excepción.
     * @param empleado El empleado a guardar.
     */
    public void guardarEmpleado(Empleado empleado) {
        if (empleado == null) {
            // Lanza excepción si el objeto es nulo (mejor práctica en la capa de servicio)
            throw new IllegalArgumentException("El objeto Empleado no puede ser nulo.");
        }

        // Validación de la edad usando la clase Validador
        if (!Validador.esEdadValida(empleado.getEdad())){
            // Lanza una excepción si la edad no es válida
            throw new IllegalArgumentException("Edad inválida. La edad (" + empleado.getEdad() + ") debe estar entre " + Validador.EDAD_MINIMA + " y " + Validador.EDAD_MAXIMA + ".");
        }

        // Si la edad es válida, se procede a guardar
        repositorio.guardar(empleado);
    }

    /**
     * Lista todos los empleados del repositorio.
     * @return Lista de empleados.
     */
    public List<Empleado> listar() { // <-- Renombrado a listar()
        return repositorio.listar();
    }
}
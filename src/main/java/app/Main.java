package app;

import Repositorio.EmpleadoRepositorio;
import Servicio.EmpleadoServicio;
import models.Direccion;
import models.Empleado;

public class Main {
    public static void main(String[] args) {

        EmpleadoRepositorio repositorio = new EmpleadoRepositorio();
        EmpleadoServicio service = new EmpleadoServicio(repositorio);

        System.out.println("--- INICIO DE PRUEBA DE EMPLEADOS ---");

        Direccion dir1 = new Direccion("Manuel Montt 927", "Puerto Montt", "Los Lagos");
        Direccion dir2 = new Direccion("Leonora Latorre 538", "Puerto Montt", "Los Lagos");

        // CASO 1: ÉXITO
        Empleado empleadoValido = new Empleado("Elena", 26, "elenahln@hotmail.com", 963849275);
        empleadoValido.agregarDireccion(dir1);
        empleadoValido.agregarDireccion(dir2);

        System.out.println("\n--- Intentando guardar a Elena (26 años - Válido) ---");
        empleadoValido.mostrarDatos();
        try {
            service.guardarEmpleado(empleadoValido);
        } catch (IllegalArgumentException e) {
            System.err.println("Error inesperado: Fallo al guardar a Elena: " + e.getMessage());
        }

        // CASO 2: FALLO POR LÍMITE INFERIOR
        Empleado empleadoInvalidoBajo = new Empleado("Pedro", 17, "pedro@gmail.com", 987654321);

        System.out.println("\n--- Intentando guardar a Pedro (17 años - Inválido) ---");
        try {
            service.guardarEmpleado(empleadoInvalidoBajo);
        } catch (IllegalArgumentException e) {
            System.err.println("Validación Exitosa. No se guardó a Pedro: " + e.getMessage());
        }

        // CASO 3: FALLO POR LÍMITE SUPERIOR
        Empleado empleadoInvalidoAlto = new Empleado("Juan", 66, "juan@gmail.com", 987123456);

        System.out.println("\n--- Intentando guardar a Juan (66 años - Inválido por límite superior) ---");
        try {
            service.guardarEmpleado(empleadoInvalidoAlto);
        } catch (IllegalArgumentException e) {
            System.err.println("Validación Exitosa. No se guardó a Juan: " + e.getMessage());
        }

        // LISTADO FINAL
        System.out.println("\n--- Empleados listados desde el repositorio (" + service.listar().size() + " total) ---");
        for (Empleado p : service.listar()) {
            System.out.println(p);
        }

        System.out.println("--- FIN DE PRUEBA ---");
    }
}
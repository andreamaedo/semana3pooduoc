package util;

/**
 * Clase de utilidad para realizar validaciones de negocio.
 * Todos sus métodos y constantes deben ser estáticos (static).
 */
public class Validador {

    public static final int EDAD_MINIMA = 18;
    public static final int EDAD_MAXIMA = 65;

    /**
     * Verifica si una edad está dentro del rango válido (18 a 65, ambos inclusive).
     * @param edad La edad a validar.
     * @return true si la edad es válida, false en caso contrario.
     */
    public static boolean esEdadValida(int edad) {
        return edad >= EDAD_MINIMA && edad <= EDAD_MAXIMA;
    }
}
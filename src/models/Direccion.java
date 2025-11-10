package models;

/**
 * Representa una direccion de calle, ciudad y region.
 * @author Andrea Mena
 * @version 1.0
 */
public class Direccion {

    private String calle;
    private String ciudad;
    private String region;

    /**
     * Constructor que inicializa los datos de una direccion
     * @param calle
     * @param ciudad
     * @param region
     */
    public Direccion (String calle, String ciudad, String region) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.region = region;
    }

    public String getCalle() {
        return calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getRegion() {
        return region;
    }

    /**
     * Retorna una representación en String de la direccion
     * @return la direccion completa como String
     */
    @Override
    public String toString() {
        return calle + ", " + ciudad + " (" + region + ")";
    }
}
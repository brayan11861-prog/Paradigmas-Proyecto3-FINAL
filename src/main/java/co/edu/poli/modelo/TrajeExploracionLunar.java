package co.edu.poli.modelo;

/**
 * Representa un traje espacial especializado para exploración lunar.
 * <p>
 * El {@code TrajeExploracionLunar} extiende {@link TrajeEspacial} y añade
 * características específicas para misiones en la superficie de la Luna,
 * como resistencia a la radiación y la posible inclusión de un propulsor
 * para pequeños ajustes de movimiento.
 * </p>
 */
public class TrajeExploracionLunar extends TrajeEspacial {

    /**
     * Nivel de resistencia a la radiación del traje (por ejemplo, en unidades
     * arbitrarias o porcentaje según el diseño del sistema).
     */
    private double resistenciaRadiacion;

    /**
     * Indica si el traje cuenta con un pequeño propulsor para maniobras
     * de movilidad en la superficie lunar.
     */
    private boolean tienePropulsorPequeño;

    /**
     * Crea una nueva instancia de {@code TrajeExploracionLunar} con todos
     * los componentes y parámetros requeridos.
     *
     * @param id                      identificador único del traje
     * @param modelo                  modelo del traje
     * @param version                 versión del modelo
     * @param pesoTotal               peso total del traje
     * @param casco                   componente {@link Casco} del traje
     * @param peto                    componente {@link Peto} del traje
     * @param pantalones              componente {@link Pantalones} del traje
     * @param botas                   componente {@link Botas} del traje
     * @param guantes                 componente {@link Guantes} del traje
     * @param soporteVital            sistema de {@link SoporteVital} asociado
     * @param resistenciaRadiacion    nivel de resistencia a la radiación
     * @param tienePropulsorPequeño   {@code true} si el traje cuenta con
     *                                propulsor pequeño, {@code false} en caso contrario
     */
    public TrajeExploracionLunar(String id, String modelo, String version, double pesoTotal,
                                 Casco casco, Peto peto, Pantalones pantalones, Botas botas,
                                 Guantes guantes, SoporteVital soporteVital,
                                 double resistenciaRadiacion, boolean tienePropulsorPequeño) {
        super(id, modelo, version, pesoTotal, casco, peto, pantalones, botas, guantes, soporteVital);
        this.resistenciaRadiacion = resistenciaRadiacion;
        this.tienePropulsorPequeño = tienePropulsorPequeño;
    }

    /**
     * Activa el propulsor del traje si está disponible.
     * <p>
     * Si el traje cuenta con propulsor, se muestra un mensaje indicando
     * que ha sido activado; de lo contrario, se indica que este traje
     * no posee propulsor.
     * </p>
     */
    public void activarPropulsor() {
        if (tienePropulsorPequeño) {
            System.out.println("Propulsor lunar activado.");
        } else {
            System.out.println("Este traje no posee propulsor.");
        }
    }

    /**
     * Devuelve una representación en texto del traje de exploración lunar,
     * incluyendo los datos básicos del {@link TrajeEspacial} y las propiedades
     * específicas de exploración lunar.
     *
     * @return cadena con la descripción del traje de exploración lunar
     */
    @Override
    public String toString() {
        return "TrajeExploracionLunar{" + super.toString() +
                ", resistenciaRadiacion=" + resistenciaRadiacion +
                ", tienePropulsorPequeño=" + tienePropulsorPequeño +
                '}';
    }
}

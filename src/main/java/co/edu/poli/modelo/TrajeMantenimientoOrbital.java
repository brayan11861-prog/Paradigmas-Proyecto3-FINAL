package co.edu.poli.modelo;

/**
 * Representa un traje espacial especializado para tareas de mantenimiento en órbita.
 * <p>
 * El {@code TrajeMantenimientoOrbital} extiende {@link TrajeEspacial} y añade
 * funcionalidades específicas para labores de reparación y mantenimiento de estructuras
 * orbitales, como herramientas integradas y posible conexión robótica.
 * </p>
 */
public class TrajeMantenimientoOrbital extends TrajeEspacial {

    /**
     * Cantidad de herramientas integradas directamente en el traje
     * para realizar tareas de mantenimiento orbital.
     */
    private int cantidadHerramientasIntegradas;

    /**
     * Indica si el traje tiene la capacidad de conectarse con sistemas
     * o brazos robóticos externos para asistencia en tareas de mantenimiento.
     */
    private boolean tieneConexionRobotica;

    /**
     * Crea una nueva instancia de {@code TrajeMantenimientoOrbital} con todos
     * los componentes y características necesarias.
     *
     * @param id                           identificador único del traje
     * @param modelo                       modelo del traje
     * @param version                      versión del modelo
     * @param pesoTotal                    peso total del traje
     * @param casco                        componente {@link Casco} del traje
     * @param peto                         componente {@link Peto} del traje
     * @param pantalones                   componente {@link Pantalones} del traje
     * @param botas                        componente {@link Botas} del traje
     * @param guantes                      componente {@link Guantes} del traje
     * @param soporteVital                 sistema de {@link SoporteVital} asociado al traje
     * @param cantidadHerramientasIntegradas número de herramientas integradas en el traje
     * @param tieneConexionRobotica        {@code true} si el traje puede conectarse a sistemas robóticos,
     *                                     {@code false} en caso contrario
     */
    public TrajeMantenimientoOrbital(String id, String modelo, String version, double pesoTotal,
                                     Casco casco, Peto peto,
                                     Pantalones pantalones, Botas botas,
                                     Guantes guantes, SoporteVital soporteVital,
                                     int cantidadHerramientasIntegradas, boolean tieneConexionRobotica) {
        super(id, modelo, version, pesoTotal, casco, peto, pantalones, botas, guantes, soporteVital);
        this.cantidadHerramientasIntegradas = cantidadHerramientasIntegradas;
        this.tieneConexionRobotica = tieneConexionRobotica;
    }

    /**
     * Intenta establecer la conexión del traje con un sistema o brazo robótico.
     * <p>
     * Si el traje cuenta con capacidad de conexión robótica, se muestra un mensaje
     * indicando que la conexión se ha realizado. De lo contrario, se notifica que
     * este traje no dispone de dicha característica.
     * </p>
     */
    public void conectarRobot() {
        if (tieneConexionRobotica)
            System.out.println("Conectado al brazo robótico de mantenimiento.");
        else
            System.out.println("Este traje no tiene conexión robótica.");
    }

    /**
     * Devuelve una representación en texto del traje de mantenimiento orbital,
     * incluyendo la información básica del {@link TrajeEspacial} y los datos
     * específicos de herramientas y conexión robótica.
     *
     * @return cadena con la descripción del traje de mantenimiento orbital
     */
    @Override
    public String toString() {
        return "TrajeMantenimientoOrbital{" + super.toString() +
                ", cantidadHerramientasIntegradas=" + cantidadHerramientasIntegradas +
                ", tieneConexionRobotica=" + tieneConexionRobotica +
                '}';
    }
}

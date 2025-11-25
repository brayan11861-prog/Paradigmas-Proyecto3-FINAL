package co.edu.poli.modelo;

/**
 * Representa un traje espacial especializado para situaciones de emergencia,
 * extendiendo la funcionalidad de {@link TrajeEspacial} e incorporando
 * un {@link SistemaEmergencia} y un nivel de protección contra radiación.
 */
public class TrajeEmergencia extends TrajeEspacial {

    /**
     * Sistema de emergencia asociado al traje, encargado de gestionar
     * alertas y recursos adicionales en caso de incidente.
     */
    private SistemaEmergencia sistemaEmergencia;

    /**
     * Nivel de protección contra radiación que ofrece el traje.
     * Suele representarse como un valor entero que indica la capacidad
     * de aislamiento o blindaje.
     */
    private int nivelProteccionRadiacion;

    /**
     * Construye un traje de emergencia con todos sus componentes
     * físicos y sistemas internos.
     *
     * @param id                         identificador único del traje
     * @param modelo                     modelo del traje
     * @param version                    versión del modelo
     * @param pesoTotal                  peso total del traje
     * @param casco                      componente {@link Casco} del traje
     * @param peto                       componente {@link Peto} del traje
     * @param pantalones                 componente {@link Pantalones} del traje
     * @param botas                      componente {@link Botas} del traje
     * @param guantes                    componente {@link Guantes} del traje
     * @param soporteVital               sistema de {@link SoporteVital} asociado al traje
     * @param sistemaEmergencia          sistema de {@link SistemaEmergencia} del traje
     * @param nivelProteccionRadiacion   nivel de protección contra radiación del traje
     */
    public TrajeEmergencia(String id, String modelo, String version, double pesoTotal,
                           Casco casco, Peto peto, Pantalones pantalones, Botas botas,
                           Guantes guantes, SoporteVital soporteVital,
                           SistemaEmergencia sistemaEmergencia, int nivelProteccionRadiacion) {
        super(id, modelo, version, pesoTotal, casco, peto, pantalones, botas, guantes, soporteVital);
        this.sistemaEmergencia = sistemaEmergencia;
        this.nivelProteccionRadiacion = nivelProteccionRadiacion;
    }

    /**
     * Activa el modo de emergencia del traje e imprime un mensaje indicando
     * que el traje está protegiendo al astronauta.
     */
    public void activarEmergencia() {
        System.out.println(" Emergencia activada: el traje " + getModelo() + " está protegiendo al astronauta.");
    }

    /**
     * Devuelve una representación en texto del traje de emergencia,
     * incluyendo los datos heredados de {@link TrajeEspacial}, el nivel
     * de protección contra radiación y el estado del sistema de emergencia.
     *
     * @return cadena con la información relevante del traje de emergencia
     */
    @Override
    public String toString() {
        return "TrajeEmergencia [" + super.toString() +
                ", nivelProteccionRadiacion=" + nivelProteccionRadiacion +
                ", sistemaEmergencia=" + (sistemaEmergencia != null ? sistemaEmergencia : "No asignado") +
                "]";
    }

    /**
     * Obtiene el sistema de emergencia asociado al traje.
     *
     * @return sistema de emergencia del traje
     */
    public SistemaEmergencia getSistemaEmergencia() {
        return sistemaEmergencia;
    }

    /**
     * Asigna un sistema de emergencia al traje.
     *
     * @param sistemaEmergencia nuevo sistema de emergencia a asociar
     */
    public void setSistemaEmergencia(SistemaEmergencia sistemaEmergencia) {
        this.sistemaEmergencia = sistemaEmergencia;
    }

    /**
     * Obtiene el nivel de protección contra radiación del traje.
     *
     * @return nivel de protección contra radiación
     */
    public int getNivelProteccionRadiacion() {
        return nivelProteccionRadiacion;
    }

    /**
     * Establece el nivel de protección contra radiación del traje.
     *
     * @param nivelProteccionRadiacion nuevo nivel de protección
     */
    public void setNivelProteccionRadiacion(int nivelProteccionRadiacion) {
        this.nivelProteccionRadiacion = nivelProteccionRadiacion;
    }
}

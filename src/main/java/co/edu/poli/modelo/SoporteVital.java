package co.edu.poli.modelo;

/**
 * Representa el sistema de soporte vital de un traje o módulo,
 * encargado de mantener condiciones seguras para la vida humana
 * (oxígeno, temperatura y presión).
 * <p>
 * Extiende la clase {@link Sistema}.
 */
public class SoporteVital extends Sistema {

    /** Porcentaje de oxígeno disponible en el sistema. */
    private double nivelOxigeno;

    /** Temperatura interna (en grados Celsius) controlada por el sistema. */
    private double temperatura;

    /** Presión interna (en atmósferas) que mantiene el sistema. */
    private double presionInterna;

    /**
     * Construye un sistema de soporte vital con los parámetros indicados.
     *
     * @param nombre          nombre del sistema de soporte vital
     * @param nivelOxigeno    nivel de oxígeno inicial (en %)
     * @param temperatura     temperatura interna inicial (en °C)
     * @param presionInterna  presión interna inicial (en atm)
     */
    public SoporteVital(String nombre, double nivelOxigeno, double temperatura, double presionInterna) {
        super(nombre);
        this.nivelOxigeno = nivelOxigeno;
        this.temperatura = temperatura;
        this.presionInterna = presionInterna;
    }

    /**
     * Activa el sistema de soporte vital y muestra un mensaje indicando
     * que el oxígeno se encuentra estable.
     */
    @Override
    public void activar() {
        activo = true;
        System.out.println("Soporte vital activado. Oxígeno estable.");
    }

    /**
     * Desactiva el sistema de soporte vital y muestra un mensaje en consola.
     */
    @Override
    public void desactivar() {
        activo = false;
        System.out.println("Soporte vital desactivado.");
    }

    /**
     * Muestra en consola los valores actuales monitoreados por el sistema:
     * nivel de oxígeno, temperatura y presión interna.
     */
    public void monitorear() {
        System.out.println("Monitoreando: O₂=" + nivelOxigeno + "%, T=" + temperatura +
                "°C, P=" + presionInterna + " atm.");
    }

    /**
     * Devuelve una representación en texto del estado actual del sistema
     * de soporte vital.
     *
     * @return una cadena con nombre, nivel de oxígeno, temperatura,
     *         presión interna y estado de activación
     */
    @Override
    public String toString() {
        return "SoporteVital{" +
                "nombre='" + nombre + '\'' +
                ", nivelOxigeno=" + nivelOxigeno +
                ", temperatura=" + temperatura +
                ", presionInterna=" + presionInterna +
                ", activo=" + activo +
                '}';
    }
}

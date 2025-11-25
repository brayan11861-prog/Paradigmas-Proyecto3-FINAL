package co.edu.poli.modelo;

/**
 * Representa un sensor de movimiento utilizado para detectar
 * actividad o desplazamiento con una cierta sensibilidad.
 * <p>
 * El sensor puede activarse o desactivarse y, al detectar movimiento,
 * muestra información sobre la sensibilidad configurada.
 */
public class SensorMovimiento {

    /** Tipo de sensor de movimiento (por ejemplo: infrarrojo, ultrasónico, etc.). */
    private String tipo;

    /** Sensibilidad del sensor de movimiento. */
    private double sensibilidad;

    /** Indica si el sensor se encuentra activo o no. */
    private boolean activo;

    /**
     * Crea un nuevo sensor de movimiento con el tipo y la sensibilidad indicados.
     * El sensor se inicializa desactivado.
     *
     * @param tipo         tipo de sensor de movimiento
     * @param sensibilidad nivel de sensibilidad del sensor
     */
    public SensorMovimiento(String tipo, double sensibilidad) {
        this.tipo = tipo;
        this.sensibilidad = sensibilidad;
        this.activo = false;
    }

    /**
     * Activa el sensor de movimiento.
     * Una vez activo, puede detectar movimiento.
     */
    public void activar() {
        activo = true;
        System.out.println("Sensor de movimiento activado.");
    }

    /**
     * Simula la detección de movimiento por parte del sensor.
     * <ul>
     *     <li>Si el sensor está activo, muestra un mensaje indicando
     *     que se detectó movimiento y la sensibilidad configurada.</li>
     *     <li>Si el sensor está desactivado, muestra un mensaje indicando
     *     que el sensor no está activo.</li>
     * </ul>
     */
    public void detectarMovimiento() {
        if (activo)
            System.out.println("Movimiento detectado con sensibilidad: " + sensibilidad);
        else
            System.out.println("Sensor desactivado.");
    }

    /**
     * Devuelve una representación en texto del sensor de movimiento,
     * incluyendo tipo, sensibilidad y estado de activación.
     *
     * @return cadena con la información del sensor
     */
    @Override
    public String toString() {
        return "SensorMovimiento{" +
                "tipo='" + tipo + '\'' +
                ", sensibilidad=" + sensibilidad +
                ", activo=" + activo +
                '}';
    }
}

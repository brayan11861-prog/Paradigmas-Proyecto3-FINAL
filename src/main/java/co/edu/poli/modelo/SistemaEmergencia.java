package co.edu.poli.modelo;

/**
 * Representa un sistema de emergencia que extiende la clase {@link Sistema}
 * y se encarga de gestionar situaciones críticas mediante niveles de alerta
 * y suministro de oxígeno extra si es necesario.
 */
public class SistemaEmergencia extends Sistema {

    /** Nivel de alerta del sistema de emergencia (por ejemplo, de 0 a 10). */
    private double nivelAlerta;

    /** Indica si el sistema cuenta con oxígeno extra disponible. */
    private boolean oxigenoExtra;

    /**
     * Crea una nueva instancia de {@code SistemaEmergencia} con el nombre,
     * nivel de alerta y disponibilidad de oxígeno extra especificados.
     *
     * @param nombre       nombre del sistema de emergencia
     * @param nivelAlerta  nivel de alerta configurado para el sistema
     * @param oxigenoExtra {@code true} si el sistema dispone de oxígeno extra,
     *                     {@code false} en caso contrario
     */
    public SistemaEmergencia(String nombre, double nivelAlerta, boolean oxigenoExtra) {
        super(nombre);
        this.nivelAlerta = nivelAlerta;
        this.oxigenoExtra = oxigenoExtra;
    }

    /**
     * Activa el sistema de emergencia y muestra un mensaje indicando
     * el nivel de alerta actual.
     */
    @Override
    public void activar() {
        activo = true;
        System.out.println(" Sistema de emergencia activado. Nivel de alerta: " + nivelAlerta);
    }

    /**
     * Desactiva el sistema de emergencia y muestra un mensaje en consola.
     */
    @Override
    public void desactivar() {
        activo = false;
        System.out.println("Sistema de emergencia desactivado.");
    }

    /**
     * Devuelve una representación en texto del sistema de emergencia,
     * incluyendo su nombre, nivel de alerta, disponibilidad de oxígeno extra
     * y estado de activación.
     *
     * @return cadena de texto con la información del sistema de emergencia
     */
    @Override
    public String toString() {
        return "SistemaEmergencia{" +
                "nombre='" + nombre + '\'' +
                ", nivelAlerta=" + nivelAlerta +
                ", oxigenoExtra=" + oxigenoExtra +
                ", activo=" + activo +
                '}';
    }
}

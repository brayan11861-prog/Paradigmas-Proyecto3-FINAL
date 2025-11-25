package co.edu.poli.modelo;

import java.io.Serializable;

/**
 * Representa el peto (parte del torso) de un traje espacial.
 * <p>
 * El peto ofrece protección adicional a la zona del pecho y puede
 * tener distintos niveles de protección y refuerzos.
 * Esta clase extiende {@link Componente} e implementa {@link Serializable}.
 */
public class Peto extends Componente implements Serializable {

    /** Nivel de protección que ofrece el peto (por ejemplo, contra impactos). */
    private double nivelProteccion;

    /** Indica si el peto tiene refuerzo adicional en la zona del pecho. */
    private boolean tieneRefuerzoPecho;

    /**
     * Crea una nueva instancia de {@code Peto} con los valores especificados.
     *
     * @param nombre             nombre del componente
     * @param material           material principal del peto
     * @param peso               peso del componente en kilogramos
     * @param activo             indica si el componente inicia activo
     * @param nivelProteccion    nivel de protección proporcionado por el peto
     * @param tieneRefuerzoPecho {@code true} si posee refuerzo en el pecho,
     *                           {@code false} en caso contrario
     */
    public Peto(String nombre,
                String material,
                double peso,
                boolean activo,
                double nivelProteccion,
                boolean tieneRefuerzoPecho) {
        super(nombre, material, peso, activo);
        this.nivelProteccion = nivelProteccion;
        this.tieneRefuerzoPecho = tieneRefuerzoPecho;
    }

    /**
     * Activa el peto, habilitando sus sensores de presión.
     * <p>
     * Cambia el estado a activo y muestra un mensaje por consola.
     */
    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Peto activado: sensores de presión listos.");
    }

    /**
     * Obtiene el nivel de protección del peto.
     *
     * @return nivel de protección actual
     */
    public double getNivelProteccion() {
        return nivelProteccion;
    }

    /**
     * Establece el nivel de protección del peto.
     *
     * @param nivelProteccion nuevo nivel de protección
     */
    public void setNivelProteccion(double nivelProteccion) {
        this.nivelProteccion = nivelProteccion;
    }

    /**
     * Indica si el peto cuenta con refuerzo en el pecho.
     *
     * @return {@code true} si tiene refuerzo en el pecho,
     *         {@code false} en caso contrario
     */
    public boolean isTieneRefuerzoPecho() {
        return tieneRefuerzoPecho;
    }

    /**
     * Establece si el peto debe contar con refuerzo en el pecho.
     *
     * @param tieneRefuerzoPecho {@code true} para indicar que tiene refuerzo,
     *                           {@code false} en caso contrario
     */
    public void setTieneRefuerzoPecho(boolean tieneRefuerzoPecho) {
        this.tieneRefuerzoPecho = tieneRefuerzoPecho;
    }

    /**
     * Devuelve una representación en texto del peto,
     * incluyendo los datos heredados de {@link Componente}
     * y sus atributos específicos.
     *
     * @return cadena con la descripción del objeto
     */
    @Override
    public String toString() {
        return "Peto{" + super.toString() +
                ", nivelProteccion=" + nivelProteccion +
                ", tieneRefuerzoPecho=" + tieneRefuerzoPecho +
                '}';
    }
}

package co.edu.poli.modelo;

import java.io.Serializable;

/**
 * Representa un casco que forma parte del traje espacial.
 * <p>
 * Extiende la clase {@link Componente} e incorpora propiedades específicas
 * como la presencia de visor polarizado y el nivel de oxígeno disponible.
 * Implementa {@link Serializable} para permitir su almacenamiento en archivos.
 */
public class Casco extends Componente implements Serializable {

    /** Indica si el casco cuenta con visor polarizado. */
    private boolean tieneVisorPolarizado;

    /** Nivel de oxígeno disponible en el casco (por ejemplo, en porcentaje). */
    private double nivelOxigeno;

    /**
     * Crea una nueva instancia de {@code Casco} con los parámetros indicados.
     *
     * @param nombre               nombre del componente casco
     * @param material             material principal del casco
     * @param peso                 peso del casco
     * @param activo               indica si el componente está activo inicialmente
     * @param tieneVisorPolarizado {@code true} si el casco tiene visor polarizado,
     *                             {@code false} en caso contrario
     * @param nivelOxigeno         nivel de oxígeno disponible en el casco
     */
    public Casco(String nombre, String material, double peso, boolean activo,
                 boolean tieneVisorPolarizado, double nivelOxigeno) {
        super(nombre, material, peso, activo);
        this.tieneVisorPolarizado = tieneVisorPolarizado;
        this.nivelOxigeno = nivelOxigeno;
    }

    /**
     * Activa el casco.
     * <p>
     * Marca el componente como activo y muestra un mensaje indicando
     * que el sistema de oxígeno está funcionando.
     */
    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Casco activado: sistema de oxígeno funcionando.");
    }

    /**
     * Indica si el casco tiene visor polarizado.
     *
     * @return {@code true} si tiene visor polarizado, {@code false} en caso contrario
     */
    public boolean isTieneVisorPolarizado() {
        return tieneVisorPolarizado;
    }

    /**
     * Establece si el casco debe tener visor polarizado.
     *
     * @param tieneVisorPolarizado valor booleano que indica si el casco
     *                             cuenta con visor polarizado
     */
    public void setTieneVisorPolarizado(boolean tieneVisorPolarizado) {
        this.tieneVisorPolarizado = tieneVisorPolarizado;
    }

    /**
     * Obtiene el nivel de oxígeno disponible en el casco.
     *
     * @return nivel de oxígeno del casco
     */
    public double getNivelOxigeno() {
        return nivelOxigeno;
    }

    /**
     * Actualiza el nivel de oxígeno disponible en el casco.
     *
     * @param nivelOxigeno nuevo nivel de oxígeno a establecer
     */
    public void setNivelOxigeno(double nivelOxigeno) {
        this.nivelOxigeno = nivelOxigeno;
    }

    /**
     * Devuelve una representación en cadena del casco, incluyendo la información
     * heredada de {@link Componente} y sus atributos propios.
     *
     * @return cadena de texto con los datos del casco
     */
    @Override
    public String toString() {
        return "Casco{" + super.toString() +
                ", tieneVisorPolarizado=" + tieneVisorPolarizado +
                ", nivelOxigeno=" + nivelOxigeno +
                '}';
    }
}

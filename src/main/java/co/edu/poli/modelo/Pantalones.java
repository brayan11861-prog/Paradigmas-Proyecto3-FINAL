package co.edu.poli.modelo;

import java.io.Serializable;

/**
 * Representa el componente de pantalones de un traje espacial.
 * <p>
 * Los pantalones pueden tener calefacción integrada y un cierto nivel
 * de elasticidad para brindar comodidad y protección al astronauta.
 * Esta clase extiende {@link Componente} y es serializable.
 */
public class Pantalones extends Componente implements Serializable {

    /** Indica si los pantalones cuentan con sistema de calefacción. */
    private boolean tieneCalefaccion;

    /** Nivel de elasticidad del material de los pantalones. */
    private double elasticidad;

    /**
     * Crea una nueva instancia de {@code Pantalones} con las características dadas.
     *
     * @param nombre           nombre del componente
     * @param material         material principal de los pantalones
     * @param peso             peso del componente en kilogramos
     * @param activo           indica si el componente está activo inicialmente
     * @param tieneCalefaccion indica si los pantalones tienen sistema de calefacción
     * @param elasticidad      nivel de elasticidad del material
     */
    public Pantalones(String nombre,
                      String material,
                      double peso,
                      boolean activo,
                      boolean tieneCalefaccion,
                      double elasticidad) {
        super(nombre, material, peso, activo);
        this.tieneCalefaccion = tieneCalefaccion;
        this.elasticidad = elasticidad;
    }

    /**
     * Activa el componente de pantalones, encendiendo la calefacción.
     * <p>
     * Cambia el estado a activo y muestra un mensaje por consola.
     */
    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Pantalones activados: calefacción iniciada.");
    }

    /**
     * Indica si los pantalones tienen calefacción.
     *
     * @return {@code true} si tienen calefacción, {@code false} en caso contrario
     */
    public boolean isTieneCalefaccion() {
        return tieneCalefaccion;
    }

    /**
     * Establece si los pantalones cuentan con calefacción.
     *
     * @param tieneCalefaccion {@code true} para activar la característica de calefacción,
     *                         {@code false} en caso contrario
     */
    public void setTieneCalefaccion(boolean tieneCalefaccion) {
        this.tieneCalefaccion = tieneCalefaccion;
    }

    /**
     * Obtiene el nivel de elasticidad de los pantalones.
     *
     * @return nivel de elasticidad
     */
    public double getElasticidad() {
        return elasticidad;
    }

    /**
     * Establece el nivel de elasticidad de los pantalones.
     *
     * @param elasticidad nuevo nivel de elasticidad
     */
    public void setElasticidad(double elasticidad) {
        this.elasticidad = elasticidad;
    }

    /**
     * Devuelve una representación en texto de los pantalones,
     * incluyendo la información heredada de {@link Componente}
     * y los atributos específicos de esta clase.
     *
     * @return cadena con la descripción del objeto
     */
    @Override
    public String toString() {
        return "Pantalones{" + super.toString() +
                ", tieneCalefaccion=" + tieneCalefaccion +
                ", elasticidad=" + elasticidad +
                '}';
    }
}

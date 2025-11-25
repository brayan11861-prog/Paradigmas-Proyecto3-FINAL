package co.edu.poli.modelo;

import java.io.Serializable;

/**
 * Representa unas botas que forman parte del traje espacial.
 * <p>
 * Extiende la clase {@link Componente} e incluye características específicas
 * como la propiedad antideslizante y el nivel de presión interno.
 * Implementa {@link Serializable} para permitir su persistencia en archivos.
 */
public class Botas extends Componente implements Serializable {

    /** Versión de serialización de la clase. */
    private static final long serialVersionUID = 1L;

    /** Indica si las botas son antideslizantes. */
    private boolean antideslizantes;

    /** Nivel de presión configurado en las botas (por ejemplo, en kPa). */
    private double nivelPresion;

    /**
     * Crea una nueva instancia de {@code Botas} con los parámetros indicados.
     *
     * @param nombre           nombre del componente (botas)
     * @param material         material principal de las botas
     * @param peso             peso de las botas
     * @param activo           indica si el componente está activo inicialmente
     * @param antideslizantes  indica si las botas son antideslizantes
     * @param nivelPresion     nivel de presión configurado para las botas
     */
    public Botas(String nombre, String material, double peso,
                 boolean activo, boolean antideslizantes, double nivelPresion) {
        super(nombre, material, peso, activo);
        this.antideslizantes = antideslizantes;
        this.nivelPresion = nivelPresion;
    }

    /**
     * Activa las botas.
     * <p>
     * Marca el componente como activo y muestra un mensaje indicando
     * que el ajuste de presión ha sido completado.
     */
    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Botas activadas: ajuste de presión completado.");
    }

    /**
     * Indica si las botas son antideslizantes.
     *
     * @return {@code true} si las botas son antideslizantes,
     *         {@code false} en caso contrario
     */
    public boolean isAntideslizantes() {
        return antideslizantes;
    }

    /**
     * Establece si las botas deben ser antideslizantes.
     *
     * @param antideslizantes valor booleano que indica si son antideslizantes
     */
    public void setAntideslizantes(boolean antideslizantes) {
        this.antideslizantes = antideslizantes;
    }

    /**
     * Obtiene el nivel de presión configurado en las botas.
     *
     * @return nivel de presión de las botas
     */
    public double getNivelPresion() {
        return nivelPresion;
    }

    /**
     * Actualiza el nivel de presión de las botas.
     *
     * @param nivelPresion nuevo nivel de presión a establecer
     */
    public void setNivelPresion(double nivelPresion) {
        this.nivelPresion = nivelPresion;
    }

    /**
     * Devuelve una representación en cadena de las botas, incluyendo la
     * información heredada de {@link Componente} y sus atributos propios.
     *
     * @return cadena de texto con los datos de las botas
     */
    @Override
    public String toString() {
        return "Botas{" + super.toString() +
                ", antideslizantes=" + antideslizantes +
                ", nivelPresion=" + nivelPresion +
                '}';
    }
}


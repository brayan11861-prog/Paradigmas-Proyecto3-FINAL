package co.edu.poli.modelo;

/**
 * Representa las medidas físicas básicas de una persona o elemento,
 * incluyendo altura, peso y talla. Esta clase puede ser utilizada
 * para ajustar trajes espaciales u otros equipos según las dimensiones
 * del usuario.
 */
public class Medida {

    /** Altura en metros. */
    private double altura;

    /** Peso en kilogramos. */
    private double peso;

    /** Talla (unidad libre, por ejemplo número de ropa o traje). */
    private double talla;

    /**
     * Construye un nuevo objeto {@code Medida} con los valores indicados.
     *
     * @param altura altura en metros
     * @param peso   peso en kilogramos
     * @param talla  talla asociada (por ejemplo talla de traje)
     */
    public Medida(double altura, double peso, double talla) {
        this.altura = altura;
        this.peso = peso;
        this.talla = talla;
    }

    /**
     * Obtiene la altura.
     *
     * @return altura en metros
     */
    public double getAltura() {
        return altura;
    }

    /**
     * Establece la altura.
     *
     * @param altura nueva altura en metros
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    /**
     * Obtiene el peso.
     *
     * @return peso en kilogramos
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Establece el peso.
     *
     * @param peso nuevo peso en kilogramos
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * Obtiene la talla.
     *
     * @return talla
     */
    public double getTalla() {
        return talla;
    }

    /**
     * Establece la talla.
     *
     * @param talla nueva talla
     */
    public void setTalla(double talla) {
        this.talla = talla;
    }

    /**
     * Muestra las medidas en la salida estándar con un formato legible.
     */
    public void mostrarMedidas() {
        System.out.println(" Altura: " + altura + "m, Peso: " + peso + "kg, Talla: " + talla);
    }

    /**
     * Devuelve una representación en texto de las medidas,
     * incluyendo altura, peso y talla.
     *
     * @return cadena de texto con la información de la medida
     */
    @Override
    public String toString() {
        return "Medida{" +
                "altura=" + altura +
                ", peso=" + peso +
                ", talla=" + talla +
                '}';
    }
}

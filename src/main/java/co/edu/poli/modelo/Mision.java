package co.edu.poli.modelo;

/**
 * Representa una misión espacial con un nombre, objetivo, fecha de inicio
 * y duración en días.
 */
public class Mision {

    /** Nombre de la misión. */
    private String nombre;

    /** Objetivo principal de la misión. */
    private String objetivo;

    /** Fecha de inicio de la misión (formato libre, por ejemplo "2025-11-25"). */
    private String fechaInicio;

    /** Duración de la misión en días. */
    private int duracionDias;

    /**
     * Crea una nueva instancia de {@code Mision} con los datos proporcionados.
     *
     * @param nombre       nombre de la misión
     * @param objetivo     objetivo principal de la misión
     * @param fechaInicio  fecha de inicio de la misión
     * @param duracionDias duración de la misión en días
     */
    public Mision(String nombre, String objetivo, String fechaInicio, int duracionDias) {
        this.nombre = nombre;
        this.objetivo = objetivo;
        this.fechaInicio = fechaInicio;
        this.duracionDias = duracionDias;
    }

    /**
     * Inicia la misión mostrando un mensaje con el nombre y el objetivo.
     */
    public void iniciarMision() {
        System.out.println("Misión " + nombre + " iniciada con objetivo: " + objetivo);
    }

    /**
     * Finaliza la misión mostrando un mensaje indicando que se ha completado.
     */
    public void finalizarMision() {
        System.out.println("Misión " + nombre + " completada.");
    }

    /**
     * Obtiene el nombre de la misión.
     *
     * @return nombre de la misión
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la misión.
     *
     * @param nombre nuevo nombre de la misión
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el objetivo de la misión.
     *
     * @return objetivo de la misión
     */
    public String getObjetivo() {
        return objetivo;
    }

    /**
     * Establece el objetivo de la misión.
     *
     * @param objetivo nuevo objetivo de la misión
     */
    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    /**
     * Obtiene la fecha de inicio de la misión.
     *
     * @return fecha de inicio
     */
    public String getFechaInicio() {
        return fechaInicio;
    }

    /**
     * Establece la fecha de inicio de la misión.
     *
     * @param fechaInicio nueva fecha de inicio
     */
    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     * Obtiene la duración de la misión en días.
     *
     * @return duración en días
     */
    public int getDuracionDias() {
        return duracionDias;
    }

    /**
     * Establece la duración de la misión en días.
     *
     * @param duracionDias nueva duración en días
     */
    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    /**
     * Devuelve una representación de texto de la misión, incluyendo
     * nombre, objetivo, fecha de inicio y duración.
     *
     * @return cadena con la información de la misión
     */
    @Override
    public String toString() {
        return "Mision{" +
                "nombre='" + nombre + '\'' +
                ", objetivo='" + objetivo + '\'' +
                ", fechaInicio='" + fechaInicio + '\'' +
                ", duracionDias=" + duracionDias +
                '}';
    }
}

package co.edu.poli.modelo;

/**
 * Representa un accesorio que forma parte del equipo espacial o del
 * inventario de la misión. Un accesorio tiene un nombre, un tipo y un peso.
 */
public class Accesorio {

    /** Nombre del accesorio. */
    private String nombre;

    /** Tipo o categoría del accesorio (por ejemplo: herramienta, soporte, etc.). */
    private String tipo;

    /** Peso del accesorio en kilogramos. */
    private double peso;

    /**
     * Crea un nuevo accesorio con los datos especificados.
     *
     * @param nombre nombre del accesorio
     * @param tipo   tipo o categoría del accesorio
     * @param peso   peso del accesorio en kilogramos
     */
    public Accesorio(String nombre, String tipo, double peso) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.peso = peso;
    }

    /**
     * Obtiene el nombre del accesorio.
     *
     * @return nombre del accesorio
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza el nombre del accesorio.
     *
     * @param nombre nuevo nombre del accesorio
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el tipo del accesorio.
     *
     * @return tipo o categoría del accesorio
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Actualiza el tipo del accesorio.
     *
     * @param tipo nuevo tipo o categoría del accesorio
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Obtiene el peso del accesorio.
     *
     * @return peso del accesorio en kilogramos
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Actualiza el peso del accesorio.
     *
     * @param peso nuevo peso del accesorio en kilogramos
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * Simula la acción de conectar el accesorio al sistema o al traje.
     * Imprime un mensaje en la consola indicando que el accesorio fue conectado.
     */
    public void conectar() {
        System.out.println(" Accesorio conectado correctamente.");
    }

    /**
     * Devuelve una representación en texto del accesorio, útil para depuración
     * o registro en logs.
     *
     * @return cadena con la información del accesorio
     */
    @Override
    public String toString() {
        return "Accesorio{" +
                "nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", peso=" + peso +
                '}';
    }
}

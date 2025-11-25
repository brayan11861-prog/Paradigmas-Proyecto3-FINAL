package co.edu.poli.modelo;

/**
 * Representa una herramienta utilizada en las operaciones espaciales
 * o en el mantenimiento de los trajes y equipos.
 * <p>
 * Cada herramienta tiene un nombre, una función principal y un peso
 * asociado, lo que permite gestionar mejor la carga de trabajo y
 * el equipamiento que lleva el astronauta.
 */
public class Herramienta {

    /** Nombre de la herramienta. */
    private String nombre;

    /** Función o uso principal de la herramienta. */
    private String funcion;

    /** Peso de la herramienta en las unidades definidas por el sistema. */
    private double peso;

    /**
     * Construye una nueva herramienta con los datos indicados.
     *
     * @param nombre  nombre de la herramienta
     * @param funcion descripción de la función o uso principal de la herramienta
     * @param peso    peso de la herramienta
     */
    public Herramienta(String nombre, String funcion, double peso) {
        this.nombre = nombre;
        this.funcion = funcion;
        this.peso = peso;
    }

    /**
     * Obtiene el nombre de la herramienta.
     *
     * @return nombre de la herramienta
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la herramienta.
     *
     * @param nombre nuevo nombre de la herramienta
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la función principal de la herramienta.
     *
     * @return función o uso principal de la herramienta
     */
    public String getFuncion() {
        return funcion;
    }

    /**
     * Establece la función principal de la herramienta.
     *
     * @param funcion nueva descripción de la función de la herramienta
     */
    public void setFuncion(String funcion) {
        this.funcion = funcion;
    }

    /**
     * Obtiene el peso de la herramienta.
     *
     * @return peso de la herramienta
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Establece el peso de la herramienta.
     *
     * @param peso nuevo peso de la herramienta
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * Simula el uso de la herramienta mostrando un mensaje por consola.
     */
    public void usar() {
        System.out.println(" Usando herramienta: " + nombre);
    }

    /**
     * Devuelve una representación en cadena de la herramienta,
     * incluyendo su nombre, función y peso.
     *
     * @return cadena de texto con la información de la herramienta
     */
    @Override
    public String toString() {
        return "Herramienta{" +
                "nombre='" + nombre + '\'' +
                ", funcion='" + funcion + '\'' +
                ", peso=" + peso +
                '}';
    }
}

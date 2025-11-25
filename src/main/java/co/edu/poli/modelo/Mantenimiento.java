package co.edu.poli.modelo;

/**
 * Representa un registro de mantenimiento realizado o programado
 * dentro del sistema. Incluye información básica como el código
 * del mantenimiento, la fecha, una descripción y la persona encargada.
 */
public class Mantenimiento {

    /** Código identificador del mantenimiento. */
    private String codigo;

    /** Fecha en la que se realiza o programa el mantenimiento. */
    private String fecha;

    /** Descripción detallada del mantenimiento a realizar. */
    private String descripcion;

    /** Nombre de la persona encargada del mantenimiento. */
    private String encargado;

    /**
     * Construye un nuevo objeto {@code Mantenimiento} con los datos indicados.
     *
     * @param codigo      código identificador del mantenimiento
     * @param fecha       fecha del mantenimiento (formato libre, por ejemplo "2025-11-25")
     * @param descripcion descripción del trabajo de mantenimiento
     * @param encargado   nombre de la persona encargada del mantenimiento
     */
    public Mantenimiento(String codigo, String fecha, String descripcion, String encargado) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.encargado = encargado;
    }

    /**
     * Marca o registra la programación del mantenimiento,
     * mostrando un mensaje en la salida estándar.
     */
    public void programarMantenimiento() {
        System.out.println("Mantenimiento programado para: " + fecha);
    }

    /**
     * Obtiene el código del mantenimiento.
     *
     * @return código del mantenimiento
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Establece el código del mantenimiento.
     *
     * @param codigo nuevo código del mantenimiento
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Obtiene la fecha del mantenimiento.
     *
     * @return fecha del mantenimiento
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Establece la fecha del mantenimiento.
     *
     * @param fecha nueva fecha del mantenimiento
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Obtiene la descripción del mantenimiento.
     *
     * @return descripción del mantenimiento
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción del mantenimiento.
     *
     * @param descripcion nueva descripción del mantenimiento
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el nombre de la persona encargada del mantenimiento.
     *
     * @return nombre del encargado
     */
    public String getEncargado() {
        return encargado;
    }

    /**
     * Establece el nombre de la persona encargada del mantenimiento.
     *
     * @param encargado nuevo nombre del encargado
     */
    public void setEncargado(String encargado) {
        this.encargado = encargado;
    }

    /**
     * Devuelve una representación en texto del mantenimiento,
     * incluyendo su código, fecha, descripción y encargado.
     *
     * @return cadena de texto con la información del mantenimiento
     */
    @Override
    public String toString() {
        return "Mantenimiento{" +
                "codigo='" + codigo + '\'' +
                ", fecha='" + fecha + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", encargado='" + encargado + '\'' +
                '}';
    }
}

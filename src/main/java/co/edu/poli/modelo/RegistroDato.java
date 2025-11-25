package co.edu.poli.modelo;

import java.time.LocalDateTime;

/**
 * Representa un registro genérico de datos dentro del sistema,
 * por ejemplo eventos, acciones o anotaciones relacionadas con
 * los trajes espaciales, misiones u otros procesos.
 * <p>
 * Cada registro contiene un código identificador, un tipo,
 * una descripción y la fecha/hora en la que fue creado.
 */
public class RegistroDato {

    /** Código identificador del registro. */
    private String codigo;

    /** Tipo de registro (por ejemplo: "ERROR", "INFO", "ALERTA"). */
    private String tipo;

    /** Descripción detallada del dato o evento registrado. */
    private String descripcion;

    /** Momento exacto en el que se creó el registro. */
    private LocalDateTime fechaRegistro;

    /**
     * Crea un nuevo registro de dato estableciendo automáticamente
     * la fecha y hora de registro al momento actual.
     *
     * @param codigo      código identificador del registro
     * @param tipo        tipo o categoría del registro
     * @param descripcion descripción del contenido del registro
     */
    public RegistroDato(String codigo, String tipo, String descripcion) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fechaRegistro = LocalDateTime.now();
    }

    /**
     * Obtiene el código identificador del registro.
     *
     * @return código del registro
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Establece el código identificador del registro.
     *
     * @param codigo nuevo código del registro
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Obtiene el tipo o categoría del registro.
     *
     * @return tipo del registro
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Establece el tipo o categoría del registro.
     *
     * @param tipo nuevo tipo del registro
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Obtiene la descripción del dato o evento registrado.
     *
     * @return descripción del registro
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción del dato o evento registrado.
     *
     * @param descripcion nueva descripción del registro
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la fecha y hora en la que se creó el registro.
     *
     * @return fecha y hora de registro
     */
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    /**
     * Devuelve una representación en texto del registro,
     * incluyendo código, tipo, descripción y fecha de registro.
     *
     * @return cadena con la descripción completa del registro
     */
    @Override
    public String toString() {
        return "RegistroDato{" +
                "codigo='" + codigo + '\'' +
                ", tipo='" + tipo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}

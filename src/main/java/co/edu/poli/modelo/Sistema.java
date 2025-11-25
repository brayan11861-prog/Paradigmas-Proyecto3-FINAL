package co.edu.poli.modelo;

/**
 * Representa un sistema genérico dentro de la aplicación,
 * el cual puede estar activo o inactivo.
 * <p>
 * Esta clase es abstracta y sirve como base para distintos tipos
 * de sistemas específicos (por ejemplo, sistemas de soporte vital,
 * comunicaciones, monitoreo, etc.), que deben implementar la lógica
 * de activación y desactivación.
 */
public abstract class Sistema {

    /** Nombre del sistema. */
    protected String nombre;

    /** Indica si el sistema se encuentra activo o no. */
    protected boolean activo;

    /**
     * Crea un nuevo sistema con el nombre especificado.
     * Por defecto, el sistema se inicializa inactivo.
     *
     * @param nombre nombre identificador del sistema
     */
    public Sistema(String nombre) {
        this.nombre = nombre;
        this.activo = false;
    }

    /**
     * Activa el sistema.
     * <p>
     * La implementación concreta se define en las clases hijas.
     */
    public abstract void activar();

    /**
     * Desactiva el sistema.
     * <p>
     * La implementación concreta se define en las clases hijas.
     */
    public abstract void desactivar();

    /**
     * Indica si el sistema se encuentra actualmente activo.
     *
     * @return {@code true} si el sistema está activo, {@code false} en caso contrario
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Permite cambiar el estado de activación del sistema.
     *
     * @param activo nuevo estado del sistema ({@code true} para activo, {@code false} para inactivo)
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    /**
     * Devuelve una representación en texto del sistema,
     * incluyendo su nombre y su estado de activación.
     *
     * @return cadena de texto con la información básica del sistema
     */
    @Override
    public String toString() {
        return "Sistema{" +
                "nombre='" + nombre + '\'' +
                ", activo=" + activo +
                '}';
    }
}

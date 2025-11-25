package co.edu.poli.modelo;

/**
 * Representa un sistema de filtrado de aire (u otro fluido) que extiende la clase {@link Sistema}.
 * Administra el tipo de filtro usado y el nivel de pureza que maneja.
 */
public class SistemaFiltrado extends Sistema {

    /** Tipo de filtro que utiliza el sistema (por ejemplo, HEPA, carbón activado, etc.). */
    private String tipoFiltro;

    /** Nivel de pureza alcanzado por el sistema de filtrado (por ejemplo, en porcentaje). */
    private int nivelPureza;

    /**
     * Crea una nueva instancia de {@code SistemaFiltrado} con el nombre,
     * tipo de filtro y nivel de pureza especificados.
     *
     * @param nombre      nombre del sistema de filtrado
     * @param tipoFiltro  tipo de filtro utilizado por el sistema
     * @param nivelPureza nivel de pureza ofrecido por el sistema (por ejemplo, 0–100)
     */
    public SistemaFiltrado(String nombre, String tipoFiltro, int nivelPureza) {
        super(nombre);
        this.tipoFiltro = tipoFiltro;
        this.nivelPureza = nivelPureza;
    }

    /**
     * Activa el sistema de filtrado y muestra un mensaje indicando
     * el tipo de filtro en uso.
     */
    @Override
    public void activar() {
        activo = true;
        System.out.println("Sistema de filtrado activado con filtro " + tipoFiltro);
    }

    /**
     * Desactiva el sistema de filtrado y muestra un mensaje en consola.
     */
    @Override
    public void desactivar() {
        activo = false;
        System.out.println("Sistema de filtrado desactivado.");
    }

    /**
     * Reemplaza el filtro actual del sistema por uno nuevo.
     *
     * @param nuevoFiltro nuevo tipo de filtro que se va a instalar
     */
    public void reemplazarFiltro(String nuevoFiltro) {
        this.tipoFiltro = nuevoFiltro;
        System.out.println("Filtro reemplazado por: " + nuevoFiltro);
    }

    /**
     * Devuelve una representación en texto del sistema de filtrado,
     * incluyendo la información heredada de {@link Sistema},
     * el tipo de filtro y el nivel de pureza.
     *
     * @return cadena de texto con la información del sistema de filtrado
     */
    @Override
    public String toString() {
        return "SistemaFiltrado{" + super.toString() +
                ", tipoFiltro='" + tipoFiltro + '\'' +
                ", nivelPureza=" + nivelPureza +
                '}';
    }
}

package co.edu.poli.modelo;

import java.util.ArrayList;

/**
 * Representa un inventario asociado al sistema, donde se almacenan
 * herramientas y accesorios clasificados por un código y una categoría.
 * <p>
 * El inventario permite gestionar colecciones de {@link Herramienta} y
 * {@link Accesorio}, así como consultar sus datos básicos.
 */
public class Inventario {

    /** Código identificador del inventario. */
    private String codigo;

    /** Categoría del inventario (por ejemplo: "Mantenimiento", "Exploración", etc.). */
    private String categoria;

    /** Descripción general del inventario. */
    private String descripcion;

    /** Lista de herramientas asociadas a este inventario. */
    private ArrayList<Herramienta> herramientas;

    /** Lista de accesorios asociados a este inventario. */
    private ArrayList<Accesorio> accesorios;

    /**
     * Construye un inventario con los datos básicos indicados.
     *
     * @param codigo      código identificador del inventario
     * @param categoria   categoría a la que pertenece el inventario
     * @param descripcion descripción general del contenido o uso del inventario
     */
    public Inventario(String codigo, String categoria, String descripcion) {
        this.codigo = codigo;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.herramientas = new ArrayList<>();
        this.accesorios = new ArrayList<>();
    }

    /**
     * Agrega una herramienta a la lista de herramientas del inventario.
     *
     * @param h herramienta a agregar; si es {@code null} no se realiza ninguna acción
     */
    public void agregarHerramienta(Herramienta h) {
        if (h != null) {
            herramientas.add(h);
        }
    }

    /**
     * Agrega un accesorio a la lista de accesorios del inventario.
     *
     * @param a accesorio a agregar; si es {@code null} no se realiza ninguna acción
     */
    public void agregarAccesorio(Accesorio a) {
        if (a != null) {
            accesorios.add(a);
        }
    }

    /**
     * Obtiene la lista de herramientas almacenadas en el inventario.
     *
     * @return lista de herramientas
     */
    public ArrayList<Herramienta> getHerramientas() {
        return herramientas;
    }

    /**
     * Obtiene la lista de accesorios almacenados en el inventario.
     *
     * @return lista de accesorios
     */
    public ArrayList<Accesorio> getAccesorios() {
        return accesorios;
    }

    /**
     * Obtiene el código identificador del inventario.
     *
     * @return código del inventario
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Establece el código identificador del inventario.
     *
     * @param codigo nuevo código del inventario
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Obtiene la categoría del inventario.
     *
     * @return categoría del inventario
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Establece la categoría del inventario.
     *
     * @param categoria nueva categoría del inventario
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Obtiene la descripción general del inventario.
     *
     * @return descripción del inventario
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción general del inventario.
     *
     * @param descripcion nueva descripción del inventario
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Devuelve una representación en texto del inventario, incluyendo
     * su código, categoría, descripción y la cantidad de herramientas
     * y accesorios almacenados.
     *
     * @return cadena de texto con la información del inventario
     */
    @Override
    public String toString() {
        return "Inventario{" +
                "codigo='" + codigo + '\'' +
                ", categoria='" + categoria + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", herramientas=" + herramientas.size() +
                ", accesorios=" + accesorios.size() +
                '}';
    }
}

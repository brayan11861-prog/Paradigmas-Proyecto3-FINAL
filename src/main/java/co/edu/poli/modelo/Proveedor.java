package co.edu.poli.modelo;

/**
 * Representa a un proveedor de insumos o servicios
 * relacionados con los trajes espaciales.
 * <p>
 * Contiene información básica de contacto como nombre,
 * responsable, teléfono y dirección.
 */
public class Proveedor {

    /** Nombre del proveedor (empresa o entidad). */
    private String nombre;

    /** Persona de contacto principal del proveedor. */
    private String contacto;

    /** Teléfono del proveedor o de la persona de contacto. */
    private String telefono;

    /** Dirección física del proveedor. */
    private String direccion;

    /**
     * Crea una nueva instancia de {@code Proveedor} con la información indicada.
     *
     * @param nombre    nombre del proveedor
     * @param contacto  nombre de la persona de contacto
     * @param telefono  número de teléfono del proveedor o contacto
     * @param direccion dirección física del proveedor
     */
    public Proveedor(String nombre, String contacto, String telefono, String direccion) {
        this.nombre = nombre;
        this.contacto = contacto;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    /**
     * Obtiene el nombre del proveedor.
     *
     * @return nombre del proveedor
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del proveedor.
     *
     * @param nombre nuevo nombre del proveedor
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre de la persona de contacto principal.
     *
     * @return nombre de la persona de contacto
     */
    public String getContacto() {
        return contacto;
    }

    /**
     * Establece el nombre de la persona de contacto principal.
     *
     * @param contacto nuevo nombre de la persona de contacto
     */
    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    /**
     * Obtiene el teléfono del proveedor.
     *
     * @return número de teléfono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el teléfono del proveedor.
     *
     * @param telefono nuevo número de teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Obtiene la dirección física del proveedor.
     *
     * @return dirección del proveedor
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Establece la dirección física del proveedor.
     *
     * @param direccion nueva dirección del proveedor
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * Devuelve una representación en texto del proveedor,
     * incluyendo todos sus datos de contacto.
     *
     * @return cadena con la descripción del proveedor
     */
    @Override
    public String toString() {
        return "Proveedor{" +
                "nombre='" + nombre + '\'' +
                ", contacto='" + contacto + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}

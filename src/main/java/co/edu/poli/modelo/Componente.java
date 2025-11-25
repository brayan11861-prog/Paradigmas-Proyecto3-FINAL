package co.edu.poli.modelo;

/**
 * Clase abstracta base que representa un componente genérico
 * de un traje espacial (por ejemplo, casco, botas, guantes, etc.).
 * <p>
 * Define atributos comunes como nombre, material, peso y estado de activación,
 * además de un método abstracto {@link #activar()} que las subclases deben implementar.
 */
public abstract class Componente {

    /** Nombre del componente. */
    private String nombre;

    /** Material principal del componente. */
    private String material;

    /** Peso del componente (por ejemplo, en kilogramos). */
    private double peso;

    /** Indica si el componente se encuentra activo. */
    private boolean activo;

    /**
     * Construye un nuevo componente con los datos especificados.
     *
     * @param nombre   nombre del componente
     * @param material material del componente
     * @param peso     peso del componente
     * @param activo   indica si el componente está activo inicialmente
     */
    public Componente(String nombre, String material, double peso, boolean activo) {
        this.nombre = nombre;
        this.material = material;
        this.peso = peso;
        this.activo = activo;
    }

    /**
     * Activa el componente.
     * <p>
     * Este método debe ser implementado por las subclases para definir
     * el comportamiento específico de activación (por ejemplo, encender
     * sistemas de oxígeno, ajustar presión, etc.).
     */
    public abstract void activar();

    /**
     * Obtiene el nombre del componente.
     *
     * @return nombre del componente
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del componente.
     *
     * @param nombre nuevo nombre del componente
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el material del componente.
     *
     * @return material del componente
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Establece el material del componente.
     *
     * @param material nuevo material del componente
     */
    public void setMaterial(String material) {
        this.material = material;
    }

    /**
     * Obtiene el peso del componente.
     *
     * @return peso del componente
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Actualiza el peso del componente.
     *
     * @param peso nuevo peso del componente
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * Indica si el componente está activo.
     *
     * @return {@code true} si el componente está activo, {@code false} en caso contrario
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Cambia el estado de activación del componente.
     *
     * @param activo {@code true} para marcar el componente como activo,
     *               {@code false} para desactivarlo
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    /**
     * Devuelve una representación en cadena del componente,
     * incluyendo sus atributos principales.
     *
     * @return cadena de texto con la información del componente
     */
    @Override
    public String toString() {
        return "Componente{" +
                "nombre='" + nombre + '\'' +
                ", material='" + material + '\'' +
                ", peso=" + peso +
                ", activo=" + activo +
                '}';
    }
}


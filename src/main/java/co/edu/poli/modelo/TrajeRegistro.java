package co.edu.poli.modelo;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * Modelo de datos para representar el registro de un traje espacial
 * utilizado en la tabla de la interfaz JavaFX.
 * <p>
 * Esta clase usa {@link SimpleStringProperty} y {@link SimpleDoubleProperty}
 * para facilitar el enlace de datos (data binding) con los componentes
 * gráficos como {@code TableView} y {@code TableColumn}.
 * </p>
 */
public class TrajeRegistro {

    /**
     * Identificador único o serial del traje.
     */
    private SimpleStringProperty serial;

    /**
     * Nombre del traje espacial.
     */
    private SimpleStringProperty nombre;

    /**
     * Modelo del traje espacial.
     */
    private SimpleStringProperty modelo;

    /**
     * Versión del traje espacial.
     */
    private SimpleStringProperty version;

    /**
     * Peso del traje espacial en kilogramos.
     */
    private SimpleDoubleProperty peso;

    /**
     * Forma del casco del traje (por ejemplo: esférico, panorámico, etc.).
     */
    private SimpleStringProperty formaCasco;

    /**
     * Uso principal del traje, por ejemplo: "Misión" o "Práctica".
     */
    private SimpleStringProperty uso;

    /**
     * Crea un nuevo registro de traje para ser mostrado y manipulado
     * en la interfaz gráfica.
     *
     * @param serial     serial o identificador del traje
     * @param nombre     nombre descriptivo del traje
     * @param modelo     modelo del traje
     * @param version    versión del modelo
     * @param peso       peso total del traje en kg
     * @param formaCasco descripción de la forma del casco
     * @param uso        uso del traje (por ejemplo: "Misión", "Práctica")
     */
    public TrajeRegistro(String serial, String nombre, String modelo,
                         String version, double peso, String formaCasco,
                         String uso) {
        this.serial = new SimpleStringProperty(serial);
        this.nombre = new SimpleStringProperty(nombre);
        this.modelo = new SimpleStringProperty(modelo);
        this.version = new SimpleStringProperty(version);
        this.peso = new SimpleDoubleProperty(peso);
        this.formaCasco = new SimpleStringProperty(formaCasco);
        this.uso = new SimpleStringProperty(uso);
    }

    // --- Serial ---

    /**
     * Obtiene el serial o identificador del traje.
     *
     * @return serial del traje
     */
    public String getSerial() {
        return serial.get();
    }

    /**
     * Establece el serial o identificador del traje.
     *
     * @param s nuevo serial del traje
     */
    public void setSerial(String s) {
        serial.set(s);
    }

    // --- Nombre ---

    /**
     * Obtiene el nombre del traje.
     *
     * @return nombre del traje
     */
    public String getNombre() {
        return nombre.get();
    }

    /**
     * Establece el nombre del traje.
     *
     * @param n nuevo nombre del traje
     */
    public void setNombre(String n) {
        nombre.set(n);
    }

    // --- Modelo ---

    /**
     * Obtiene el modelo del traje.
     *
     * @return modelo del traje
     */
    public String getModelo() {
        return modelo.get();
    }

    /**
     * Establece el modelo del traje.
     *
     * @param m nuevo modelo del traje
     */
    public void setModelo(String m) {
        modelo.set(m);
    }

    // --- Versión ---

    /**
     * Obtiene la versión del traje.
     *
     * @return versión del traje
     */
    public String getVersion() {
        return version.get();
    }

    /**
     * Establece la versión del traje.
     *
     * @param v nueva versión del traje
     */
    public void setVersion(String v) {
        version.set(v);
    }

    // --- Peso ---

    /**
     * Obtiene el peso del traje en kilogramos.
     *
     * @return peso del traje
     */
    public double getPeso() {
        return peso.get();
    }

    /**
     * Establece el peso del traje en kilogramos.
     *
     * @param p nuevo peso del traje
     */
    public void setPeso(double p) {
        peso.set(p);
    }

    // --- Forma del casco ---

    /**
     * Obtiene la forma del casco del traje.
     *
     * @return forma del casco
     */
    public String getFormaCasco() {
        return formaCasco.get();
    }

    /**
     * Establece la forma del casco del traje.
     *
     * @param f nueva descripción de la forma del casco
     */
    public void setFormaCasco(String f) {
        formaCasco.set(f);
    }

    // --- Uso ---

    /**
     * Obtiene el uso principal del traje (por ejemplo: "Misión" o "Práctica").
     *
     * @return uso del traje
     */
    public String getUso() {
        return uso.get();
    }

    /**
     * Establece el uso principal del traje.
     *
     * @param u nuevo uso del traje
     */
    public void setUso(String u) {
        uso.set(u);
    }
}

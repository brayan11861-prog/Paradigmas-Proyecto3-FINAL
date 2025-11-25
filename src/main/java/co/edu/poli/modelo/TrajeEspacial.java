package co.edu.poli.modelo;

import java.io.Serializable;

/**
 * Clase abstracta que representa un traje espacial genérico.
 * <p>
 * Un {@code TrajeEspacial} está compuesto por varios elementos
 * como casco, peto, pantalones, botas, guantes y un sistema de soporte vital.
 * Además, contiene información básica como id, modelo, versión y peso total.
 * </p>
 * <p>
 * Al ser abstracta, se espera que las clases hijas como
 * {@link TrajeEmergencia} especialicen o amplíen su comportamiento.
 * </p>
 */
public abstract class TrajeEspacial implements Serializable {

    /**
     * Versión de la clase para el mecanismo de serialización.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Identificador único del traje.
     */
    private String id;

    /**
     * Modelo del traje espacial.
     */
    private String modelo;

    /**
     * Versión del modelo del traje.
     */
    private String version;

    /**
     * Peso total del traje espacial (en kilogramos).
     */
    private double pesoTotal;

    /**
     * Componente {@link Casco} del traje.
     */
    private Casco casco;

    /**
     * Componente {@link Peto} del traje.
     */
    private Peto peto;

    /**
     * Componente {@link Pantalones} del traje.
     */
    private Pantalones pantalones;

    /**
     * Componente {@link Botas} del traje.
     */
    private Botas botas;

    /**
     * Componente {@link Guantes} del traje.
     */
    private Guantes guantes;

    /**
     * Sistema de {@link SoporteVital} asociado al traje.
     */
    private SoporteVital soporteVital;

    /**
     * Constructor protegido de la clase {@code TrajeEspacial}.
     * <p>
     * Se utiliza desde las clases hijas para inicializar todos los
     * atributos principales del traje y sus componentes.
     * </p>
     *
     * @param id           identificador único del traje
     * @param modelo       modelo del traje
     * @param version      versión del modelo
     * @param pesoTotal    peso total del traje
     * @param casco        componente {@link Casco} del traje
     * @param peto         componente {@link Peto} del traje
     * @param pantalones   componente {@link Pantalones} del traje
     * @param botas        componente {@link Botas} del traje
     * @param guantes      componente {@link Guantes} del traje
     * @param soporteVital sistema de {@link SoporteVital} asociado
     */
    TrajeEspacial(String id, String modelo, String version, double pesoTotal,
                  Casco casco, Peto peto, Pantalones pantalones,
                  Botas botas, Guantes guantes, SoporteVital soporteVital) {
        this.id = id;
        this.modelo = modelo;
        this.version = version;
        this.pesoTotal = pesoTotal;
        this.casco = casco;
        this.peto = peto;
        this.pantalones = pantalones;
        this.botas = botas;
        this.guantes = guantes;
        this.soporteVital = soporteVital;
    }

    /**
     * Realiza un chequeo general del sistema del traje.
     * <p>
     * Imprime un mensaje en consola indicando que se están verificando
     * los sistemas del tipo de traje; si el soporte vital existe, se
     * llama también a su método {@link SoporteVital#monitorear()}.
     * </p>
     */
    public void realizarChequeoSistema() {
        System.out.println(" Chequeando sistemas del " + getTipo() + "...");
        if (soporteVital != null)
            soporteVital.monitorear();
    }

    /**
     * Simula la reparación del traje espacial, imprimiendo un mensaje
     * en consola que indica que el traje está siendo reparado.
     */
    public void repararTraje() {
        System.out.println(" Reparando traje " + modelo + "...");
    }

    /**
     * Obtiene el tipo de traje espacial basado en el nombre de la clase concreta.
     *
     * @return nombre simple de la clase hija que representa el tipo de traje
     */
    public String getTipo() {
        return this.getClass().getSimpleName();
    }

    /**
     * Obtiene el identificador del traje.
     *
     * @return id del traje
     */
    public String getId() {
        return id;
    }

    /**
     * Establece el identificador del traje.
     *
     * @param id nuevo identificador del traje
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Obtiene el modelo del traje.
     *
     * @return modelo del traje
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Establece el modelo del traje.
     *
     * @param modelo nuevo modelo del traje
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     * Obtiene la versión del traje.
     *
     * @return versión del traje
     */
    public String getVersion() {
        return version;
    }

    /**
     * Establece la versión del traje.
     *
     * @param version nueva versión del traje
     */
    public void setVersion(String version) {
        this.version = version;
    }

    /**
     * Obtiene el peso total del traje.
     *
     * @return peso total en kilogramos
     */
    public double getPesoTotal() {
        return pesoTotal;
    }

    /**
     * Establece el peso total del traje.
     *
     * @param pesoTotal nuevo peso total en kilogramos
     */
    public void setPesoTotal(double pesoTotal) {
        this.pesoTotal = pesoTotal;
    }

    /**
     * Obtiene el casco del traje.
     *
     * @return instancia de {@link Casco}
     */
    public Casco getCasco() {
        return casco;
    }

    /**
     * Establece el casco del traje.
     *
     * @param casco nuevo casco a asociar al traje
     */
    public void setCasco(Casco casco) {
        this.casco = casco;
    }

    /**
     * Obtiene el peto del traje.
     *
     * @return instancia de {@link Peto}
     */
    public Peto getPeto() {
        return peto;
    }

    /**
     * Establece el peto del traje.
     *
     * @param peto nuevo peto a asociar al traje
     */
    public void setPeto(Peto peto) {
        this.peto = peto;
    }

    /**
     * Obtiene los pantalones del traje.
     *
     * @return instancia de {@link Pantalones}
     */
    public Pantalones getPantalones() {
        return pantalones;
    }

    /**
     * Establece los pantalones del traje.
     *
     * @param pantalones nuevos pantalones a asociar al traje
     */
    public void setPantalones(Pantalones pantalones) {
        this.pantalones = pantalones;
    }

    /**
     * Obtiene las botas del traje.
     *
     * @return instancia de {@link Botas}
     */
    public Botas getBotas() {
        return botas;
    }

    /**
     * Establece las botas del traje.
     *
     * @param botas nuevas botas a asociar al traje
     */
    public void setBotas(Botas botas) {
        this.botas = botas;
    }

    /**
     * Obtiene los guantes del traje.
     *
     * @return instancia de {@link Guantes}
     */
    public Guantes getGuantes() {
        return guantes;
    }

    /**
     * Establece los guantes del traje.
     *
     * @param guantes nuevos guantes a asociar al traje
     */
    public void setGuantes(Guantes guantes) {
        this.guantes = guantes;
    }

    /**
     * Obtiene el sistema de soporte vital asociado al traje.
     *
     * @return instancia de {@link SoporteVital}
     */
    public SoporteVital getSoporteVital() {
        return soporteVital;
    }

    /**
     * Establece el sistema de soporte vital del traje.
     *
     * @param soporteVital nuevo sistema de soporte vital a asociar
     */
    public void setSoporteVital(SoporteVital soporteVital) {
        this.soporteVital = soporteVital;
    }

    /**
     * Devuelve una representación en texto del traje espacial,
     * incluyendo información general y el estado de algunos componentes.
     *
     * @return cadena con la descripción del traje espacial
     */
    @Override
    public String toString() {
        return "TrajeEspacial{" +
                "id='" + id + '\'' +
                ", modelo='" + modelo + '\'' +
                ", version='" + version + '\'' +
                ", pesoTotal=" + pesoTotal +
                ", casco=" + (casco != null ? "Presente" : "No incluido") +
                ", soporteVital=" + (soporteVital != null ? "Activo" : "Inactivo") +
                '}';
    }
}

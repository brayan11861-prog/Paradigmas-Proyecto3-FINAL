package co.edu.poli.modelo;

import java.io.Serializable;

/**
 * Representa un par de guantes que forman parte del traje espacial.
 * <p>
 * Los guantes extienden la funcionalidad de {@link Componente},
 * añadiendo propiedades como sensibilidad al tacto y aislamiento,
 * lo cual es importante para la manipulación de objetos en el espacio
 * y la protección frente a condiciones extremas.
 */
public class Guantes extends Componente implements Serializable {

    /** Indica si los guantes son sensibles al tacto (sensores táctiles). */
    private boolean sensiblesAlTacto;

    /** Indica si los guantes ofrecen aislamiento (por ejemplo, térmico o eléctrico). */
    private boolean aislantes;

    /**
     * Construye un nuevo objeto {@code Guantes} con los parámetros especificados.
     *
     * @param nombre            nombre del componente (guantes)
     * @param material          material del que están hechos los guantes
     * @param peso              peso de los guantes en unidades definidas por el sistema
     * @param activo            indica si el componente está activo inicialmente
     * @param sensiblesAlTacto  {@code true} si los guantes tienen sensores táctiles, {@code false} en caso contrario
     * @param aislantes         {@code true} si los guantes ofrecen aislamiento, {@code false} en caso contrario
     */
    public Guantes(String nombre,
                   String material,
                   double peso,
                   boolean activo,
                   boolean sensiblesAlTacto,
                   boolean aislantes) {
        super(nombre, material, peso, activo);
        this.sensiblesAlTacto = sensiblesAlTacto;
        this.aislantes = aislantes;
    }

    /**
     * Activa el componente guantes.
     * <p>
     * Cambia el estado interno a activo y muestra un mensaje en la consola
     * indicando que los sensores táctiles están listos.
     */
    @Override
    public void activar() {
        setActivo(true);
        System.out.println("Guantes activados: sensores táctiles listos.");
    }

    /**
     * Indica si los guantes son sensibles al tacto.
     *
     * @return {@code true} si los guantes son sensibles al tacto, {@code false} en caso contrario
     */
    public boolean isSensiblesAlTacto() {
        return sensiblesAlTacto;
    }

    /**
     * Establece si los guantes son sensibles al tacto.
     *
     * @param sensiblesAlTacto {@code true} para activar la sensibilidad al tacto,
     *                         {@code false} para desactivarla
     */
    public void setSensiblesAlTacto(boolean sensiblesAlTacto) {
        this.sensiblesAlTacto = sensiblesAlTacto;
    }

    /**
     * Indica si los guantes son aislantes.
     *
     * @return {@code true} si los guantes son aislantes, {@code false} en caso contrario
     */
    public boolean isAislantes() {
        return aislantes;
    }

    /**
     * Establece si los guantes son aislantes.
     *
     * @param aislantes {@code true} si los guantes deben comportarse como aislantes,
     *                  {@code false} en caso contrario
     */
    public void setAislantes(boolean aislantes) {
        this.aislantes = aislantes;
    }

    /**
     * Devuelve una representación en cadena de los guantes,
     * incluyendo los atributos heredados de {@link Componente}
     * y las propiedades específicas de los guantes.
     *
     * @return cadena de texto con la información de los guantes
     */
    @Override
    public String toString() {
        return "Guantes{" + super.toString() +
                ", sensiblesAlTacto=" + sensiblesAlTacto +
                ", aislantes=" + aislantes +
                '}';
    }
}

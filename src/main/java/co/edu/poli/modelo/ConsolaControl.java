package co.edu.poli.modelo;

/**
 * Representa una consola de control encargada de mostrar lecturas
 * y estados relacionados con el sistema del traje espacial o la misión.
 * <p>
 * La consola puede encenderse, apagarse y mostrar lecturas de estado
 * (por ejemplo, presión, oxígeno, temperatura, etc.).
 */
public class ConsolaControl {

    /** Identificador único de la consola de control. */
    private String id;

    /** Indica si la consola está encendida. */
    private boolean encendida;

    /** Última lectura registrada y mostrada en la consola. */
    private String ultimaLectura;

    /**
     * Crea una nueva consola de control con el identificador especificado.
     * Por defecto, la consola se inicializa apagada.
     *
     * @param id identificador de la consola de control
     */
    public ConsolaControl(String id) {
        this.id = id;
        this.encendida = false;
    }

    /**
     * Enciende la consola de control.
     * <p>
     * Cambia el estado interno a encendida y muestra un mensaje por consola.
     */
    public void encender() {
        encendida = true;
        System.out.println("Consola encendida.");
    }

    /**
     * Muestra una nueva lectura en la consola y la guarda como la última lectura registrada.
     *
     * @param lectura valor o mensaje de la lectura actual que se desea mostrar
     */
    public void mostrarLectura(String lectura) {
        this.ultimaLectura = lectura;
        System.out.println("Lectura actual: " + lectura);
    }

    /**
     * Apaga la consola de control.
     * <p>
     * Cambia el estado interno a apagada y muestra un mensaje por consola.
     */
    public void apagar() {
        encendida = false;
        System.out.println("Consola apagada.");
    }

    /**
     * Devuelve una representación en cadena de la consola de control,
     * incluyendo su identificador, estado (encendida/apagada)
     * y la última lectura registrada.
     *
     * @return cadena de texto con la información de la consola
     */
    @Override
    public String toString() {
        return "ConsolaControl{" +
                "id='" + id + '\'' +
                ", encendida=" + encendida +
                ", ultimaLectura='" + ultimaLectura + '\'' +
                '}';
    }
}

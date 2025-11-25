package co.edu.poli.modelo;

/**
 * Representa a un astronauta que participa en una misión espacial.
 * Cada astronauta tiene un nombre, una identificación, una misión actual
 * y puede tener asignado un traje espacial para sus actividades.
 */
public class Astronauta {

    /** Nombre del astronauta. */
    private String nombre;

    /** Identificación única del astronauta (ej. código interno o documento). */
    private String identificacion;

    /** Nombre o código de la misión en la que participa el astronauta. */
    private String misionActual;

    /** Traje espacial actualmente asignado al astronauta. */
    private TrajeEspacial trajeAsignado;

    /**
     * Construye un nuevo astronauta con los datos básicos.
     *
     * @param nombre          nombre del astronauta
     * @param identificacion  identificación única del astronauta
     * @param misionActual    misión en la que se encuentra asignado
     */
    public Astronauta(String nombre, String identificacion, String misionActual) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.misionActual = misionActual;
    }

    /**
     * Asigna un traje espacial al astronauta.
     * Además, muestra en consola un mensaje indicando el tipo de traje asignado.
     *
     * @param traje traje espacial que será asignado al astronauta
     */
    public void asignarTraje(TrajeEspacial traje) {
        this.trajeAsignado = traje;
        System.out.println(nombre + " ha recibido el traje " + traje.getTipo());
    }

    /**
     * Monitorea el estado del traje asignado.
     * Si existe un traje asignado, se realiza un chequeo del sistema del traje.
     * En caso contrario, se muestra un mensaje indicando que no hay traje asignado.
     */
    public void monitorearTraje() {
        if (trajeAsignado != null) {
            trajeAsignado.realizarChequeoSistema();
        } else {
            System.out.println("No hay traje asignado para " + nombre);
        }
    }

    /**
     * Obtiene el nombre del astronauta.
     *
     * @return nombre del astronauta
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza el nombre del astronauta.
     *
     * @param nombre nuevo nombre del astronauta
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Actualiza la misión actual del astronauta.
     *
     * @param misionActual nueva misión asignada al astronauta
     */
    public void setMision(String misionActual) {
        this.misionActual = misionActual;
    }
}

package co.edu.poli.servicio;

import java.util.List;
import co.edu.poli.modelo.TrajeEspacial;

/**
 * Interfaz que define las operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * y de persistencia para la gestión de objetos {@link TrajeEspacial}.
 * <p>
 * Las implementaciones de esta interfaz se encargarán de administrar
 * colecciones de trajes espaciales, ya sea en memoria, en archivos
 * u otros medios de almacenamiento.
 * </p>
 */
public interface OperacionVehiculoCRUD {

    /**
     * Registra un nuevo traje espacial en el sistema.
     *
     * @param traje objeto {@link TrajeEspacial} a crear y almacenar
     */
    void crearTraje(TrajeEspacial traje);

    /**
     * Obtiene la lista de todos los trajes espaciales registrados.
     *
     * @return lista de objetos {@link TrajeEspacial} almacenados
     */
    List<TrajeEspacial> obtenerTrajes();

    /**
     * Actualiza la información de un traje existente, identificándolo por su id.
     *
     * @param idTraje          identificador único del traje a actualizar
     * @param trajeActualizado objeto {@link TrajeEspacial} con los nuevos datos
     * @return {@code true} si el traje fue encontrado y actualizado,
     *         {@code false} si no se encontró ningún traje con ese id
     */
    boolean actualizarTraje(String idTraje, TrajeEspacial trajeActualizado);

    /**
     * Elimina un traje del sistema, identificándolo por su id.
     *
     * @param idTraje identificador único del traje a eliminar
     * @return {@code true} si el traje fue encontrado y eliminado,
     *         {@code false} si no se encontró ningún traje con ese id
     */
    boolean eliminarTraje(String idTraje);

    /**
     * Guarda la lista de trajes actuales en un archivo externo.
     *
     * @param rutaArchivo ruta del archivo donde se desea almacenar la lista
     */
    void guardarEnArchivo(String rutaArchivo);

    /**
     * Carga la lista de trajes desde un archivo previamente almacenado.
     *
     * @param rutaArchivo ruta del archivo desde donde se leerán los datos
     */
    void cargarDesdeArchivo(String rutaArchivo);
}


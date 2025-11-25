package co.edu.poli.servicio;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import co.edu.poli.modelo.TrajeEspacial;

/**
 * Implementación concreta de las operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * para la gestión de objetos {@link TrajeEspacial}.
 * <p>
 * Esta clase mantiene una lista en memoria de trajes espaciales y también
 * permite su persistencia en un archivo mediante serialización.
 * </p>
 */
public class ImplementacionVehiculoCRUD implements OperacionVehiculoCRUD {

    /**
     * Lista de trajes espaciales administrados por este servicio.
     */
    private List<TrajeEspacial> trajes;

    /**
     * Crea una nueva instancia del servicio inicializando
     * la lista interna de trajes como una lista vacía.
     */
    public ImplementacionVehiculoCRUD() {
        this.trajes = new ArrayList<>();
    }

    /**
     * Agrega un nuevo traje a la lista de trajes, siempre y cuando
     * el objeto no sea {@code null}.
     *
     * @param traje objeto {@link TrajeEspacial} a crear y registrar
     */
    @Override
    public void crearTraje(TrajeEspacial traje) {
        if (traje != null) {
            trajes.add(traje);
        }
    }

    /**
     * Devuelve la lista completa de trajes registrados.
     *
     * @return lista de {@link TrajeEspacial} actualmente almacenados
     */
    @Override
    public List<TrajeEspacial> obtenerTrajes() {
        return trajes;
    }

    /**
     * Actualiza un traje existente buscando por su identificador.
     * Si encuentra un traje con el mismo id, lo reemplaza por el
     * traje actualizado.
     *
     * @param idTraje         identificador del traje a actualizar
     * @param trajeActualizado objeto {@link TrajeEspacial} con los nuevos datos
     * @return {@code true} si el traje fue encontrado y actualizado,
     *         {@code false} en caso contrario
     */
    @Override
    public boolean actualizarTraje(String idTraje, TrajeEspacial trajeActualizado) {
        for (int i = 0; i < trajes.size(); i++) {
            TrajeEspacial t = trajes.get(i);
            if (t.getId().equals(idTraje)) {
                trajes.set(i, trajeActualizado);
                return true;
            }
        }
        return false;
    }

    /**
     * Elimina un traje de la lista buscando por su identificador.
     *
     * @param idTraje identificador del traje a eliminar
     * @return {@code true} si el traje fue encontrado y eliminado,
     *         {@code false} si no se encontró ningún traje con ese id
     */
    @Override
    public boolean eliminarTraje(String idTraje) {
        for (int i = 0; i < trajes.size(); i++) {
            TrajeEspacial t = trajes.get(i);
            if (t.getId().equals(idTraje)) {
                trajes.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Guarda la lista actual de trajes en un archivo utilizando
     * serialización de objetos.
     *
     * @param rutaArchivo ruta del archivo donde se almacenará la lista
     */
    @Override
    public void guardarEnArchivo(String rutaArchivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(trajes);
            System.out.println(" Trajes guardados en archivo: " + rutaArchivo);
        } catch (IOException e) {
            System.out.println(" Error al guardar trajes en archivo.");
            e.printStackTrace();
        }
    }

    /**
     * Carga la lista de trajes desde un archivo previamente guardado
     * mediante serialización. Si el archivo no existe, se inicializa
     * la lista como vacía.
     *
     * @param rutaArchivo ruta del archivo desde donde se leerán los trajes
     */
    @Override
    @SuppressWarnings("unchecked")
    public void cargarDesdeArchivo(String rutaArchivo) {
        File f = new File(rutaArchivo);
        if (!f.exists()) {
            System.out.println(" El archivo no existe aún. Lista de trajes vacía.");
            this.trajes = new ArrayList<>();
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))) {
            this.trajes = (List<TrajeEspacial>) ois.readObject();
            System.out.println(" Trajes cargados desde archivo: " + rutaArchivo);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(" Error al cargar trajes desde archivo.");
            e.printStackTrace();
            this.trajes = new ArrayList<>();
        }
    }
}


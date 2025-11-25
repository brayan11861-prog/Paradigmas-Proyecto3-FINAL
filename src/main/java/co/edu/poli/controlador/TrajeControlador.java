package co.edu.poli.controlador;

import co.edu.poli.modelo.TrajeRegistro;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;

/**
 * Controlador de la interfaz gráfica para el registro y gestión
 * de trajes espaciales.
 * <p>
 * Permite:
 * <ul>
 *     <li>Agregar nuevos trajes a la tabla.</li>
 *     <li>Buscar un traje por su serial.</li>
 *     <li>Editar la información del traje seleccionado.</li>
 *     <li>Eliminar el traje seleccionado.</li>
 * </ul>
 */
public class TrajeControlador {

    // --------- Columnas de la tabla ---------

    /**
     * Columna que muestra la forma del casco del traje.
     */
    @FXML
    private TableColumn<TrajeRegistro, String> Forma;

    /**
     * Columna que muestra el modelo del traje.
     */
    @FXML
    private TableColumn<TrajeRegistro, String> Modelo;

    /**
     * Columna que muestra el nombre del traje.
     */
    @FXML
    private TableColumn<TrajeRegistro, String> Nombre;

    /**
     * Columna que muestra el peso del traje.
     */
    @FXML
    private TableColumn<TrajeRegistro, Number> Peso;

    /**
     * Columna que muestra el serial (ID) del traje.
     */
    @FXML
    private TableColumn<TrajeRegistro, String> Serial;

    /**
     * Columna que muestra el uso del traje (Misión o Práctica).
     */
    @FXML
    private TableColumn<TrajeRegistro, String> Uso;

    /**
     * Columna que muestra la versión del traje.
     */
    @FXML
    private TableColumn<TrajeRegistro, String> Version;

    // --------- Tabla principal ---------

    /**
     * Tabla que contiene la lista de trajes registrados.
     */
    @FXML
    private TableView<TrajeRegistro> tablaTrajes;

    // --------- Otros controles de la vista ---------

    /**
     * Etiqueta que describe el uso del traje.
     */
    @FXML
    private Label Label;

    /**
     * RadioButton que indica que el traje será usado en misión.
     */
    @FXML
    private RadioButton Mision;

    /**
     * RadioButton que indica que el traje será usado para práctica.
     */
    @FXML
    private RadioButton Practica;

    /**
     * Botón para agregar un nuevo traje a la tabla.
     */
    @FXML
    private Button btt1;

    /**
     * Botón para buscar un traje por serial.
     */
    @FXML
    private Button btt2;

    /**
     * Botón para eliminar el traje seleccionado.
     */
    @FXML
    private Button btt3;

    /**
     * Botón para editar los datos del traje seleccionado.
     */
    @FXML
    private Button btt4;

    /**
     * Campo de texto superior para buscar por serial.
     */
    @FXML
    private TextField buscar;

    /**
     * Imagen de fondo superior.
     */
    @FXML
    private ImageView imagen1;

    /**
     * Imagen de fondo inferior.
     */
    @FXML
    private ImageView imagen2;

    /**
     * Imagen asociada a la acción de registrar.
     */
    @FXML
    private ImageView imagenmini1;

    /**
     * Imagen asociada a la acción de ver/buscar.
     */
    @FXML
    private ImageView imagenmini2;

    /**
     * Imagen asociada a la acción de eliminar.
     */
    @FXML
    private ImageView imagenmini3;

    /**
     * Imagen asociada a la acción de editar/actualizar.
     */
    @FXML
    private ImageView imagenmini4;

    /**
     * Campo de texto para el serial (ID) del traje.
     */
    @FXML
    private TextField txf1;

    /**
     * Campo de texto para el nombre del traje.
     */
    @FXML
    private TextField txf2;

    /**
     * Campo de texto para el modelo del traje.
     */
    @FXML
    private TextField txf3;

    /**
     * Campo de texto para la versión del traje.
     */
    @FXML
    private TextField txf4;

    /**
     * Campo de texto para el peso del traje (en kg).
     */
    @FXML
    private TextField txf5;

    /**
     * Campo de texto para la forma del casco del traje.
     */
    @FXML
    private TextField txf6;

    // --------- Datos ---------

    /**
     * Lista observable que almacena los trajes registrados
     * y se muestra en la tabla.
     */
    private ObservableList<TrajeRegistro> listaTrajes = FXCollections.observableArrayList();

    /**
     * Método de inicialización que se ejecuta automáticamente
     * cuando se carga el FXML.
     * <p>
     * Se encarga de:
     * <ul>
     *     <li>Configurar las columnas de la tabla.</li>
     *     <li>Enlazar la tabla con la lista de trajes.</li>
     *     <li>Configurar la selección simple de filas.</li>
     * </ul>
     */
    @FXML
    public void initialize() {
        // Configurar columnas (enlazar con getters de TrajeRegistro)
        Serial.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getSerial()));
        Nombre.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNombre()));
        Modelo.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getModelo()));
        Version.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getVersion()));
        Peso.setCellValueFactory(c -> new javafx.beans.property.SimpleDoubleProperty(c.getValue().getPeso()));
        Forma.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getFormaCasco()));
        Uso.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getUso()));

        // Conectar la lista con la tabla
        tablaTrajes.setItems(listaTrajes);

        // Seleccionar solo una fila a la vez
        tablaTrajes.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    }

    /**
     * Maneja el evento del botón "Agregar".
     * <p>
     * Crea un nuevo {@link TrajeRegistro} con los datos capturados
     * en los campos de texto, lo valida y lo agrega a la lista
     * que alimenta la tabla.
     *
     * @param event evento de acción generado por el botón.
     */
    @FXML
    void agregar(ActionEvent event) {
        try {
            String serial = txf1.getText().trim();
            String nombre = txf2.getText().trim();
            String modelo = txf3.getText().trim();
            String version = txf4.getText().trim();
            String pesoStr = txf5.getText().trim();
            String forma = txf6.getText().trim();

            if (serial.isEmpty() || nombre.isEmpty() || modelo.isEmpty() ||
                version.isEmpty() || pesoStr.isEmpty() || forma.isEmpty()) {
                mostrarAlerta("Campos incompletos", "Por favor llena todos los campos.");
                return;
            }

            double peso = Double.parseDouble(pesoStr);

            String uso;
            if (Mision.isSelected()) {
                uso = "Misión";
            } else if (Practica.isSelected()) {
                uso = "Práctica";
            } else {
                mostrarAlerta("Uso no seleccionado", "Selecciona si el traje es de Misión o Práctica.");
                return;
            }

            TrajeRegistro nuevo = new TrajeRegistro(serial, nombre, modelo, version, peso, forma, uso);
            listaTrajes.add(nuevo);

            limpiarCampos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Error en peso", "El peso debe ser un número (ej: 75.5).");
        }
    }

    /**
     * Maneja el evento del botón "Buscar".
     * <p>
     * Busca un traje por su serial. Primero toma el texto de la
     * barra de búsqueda superior y, si está vacía, usa el campo
     * de serial de abajo. Si encuentra el traje:
     * <ul>
     *     <li>Lo selecciona en la tabla.</li>
     *     <li>Rellena los campos con sus datos.</li>
     * </ul>
     *
     * @param event evento de acción generado por el botón.
     */
    @FXML
    void buscar(ActionEvent event) {
        String serialBusqueda = null;

        // Primero miramos la barra de búsqueda de arriba
        if (buscar != null && buscar.getText() != null && !buscar.getText().isBlank()) {
            serialBusqueda = buscar.getText().trim();
        }

        // Si está vacía, miramos el campo Serial (ID) de abajo
        if ((serialBusqueda == null || serialBusqueda.isBlank())
                && txf1 != null && txf1.getText() != null && !txf1.getText().isBlank()) {
            serialBusqueda = txf1.getText().trim();
        }

        // Si sigue vacío, mostramos el mensaje
        if (serialBusqueda == null || serialBusqueda.isBlank()) {
            mostrarAlerta("Búsqueda", "Por favor ingresa un serial para buscar.");
            return;
        }

        // Buscar en la lista
        TrajeRegistro encontrado = null;
        for (TrajeRegistro t : listaTrajes) {
            if (t.getSerial().equalsIgnoreCase(serialBusqueda)) {
                encontrado = t;
                break;
            }
        }

        // Mostrar resultado
        if (encontrado != null) {
            tablaTrajes.getSelectionModel().select(encontrado);
            tablaTrajes.scrollTo(encontrado);

            // Rellenar los campos con los datos encontrados
            cargarEnCampos(encontrado);

            mostrarAlerta("Búsqueda", "Traje con serial " + serialBusqueda + " encontrado.");
        } else {
            mostrarAlerta("Búsqueda", "No se encontró ningún traje con el serial: " + serialBusqueda);
        }
    }

    /**
     * Maneja el evento del botón "Editar".
     * <p>
     * Toma el traje seleccionado en la tabla y actualiza sus datos
     * según el contenido de los campos de texto. Luego refresca la tabla.
     *
     * @param event evento de acción generado por el botón.
     */
    @FXML
    void editar(ActionEvent event) {
        TrajeRegistro seleccionado = tablaTrajes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Editar", "Selecciona primero un traje en la tabla.");
            return;
        }

        try {
            String serial = txf1.getText().trim();
            String nombre = txf2.getText().trim();
            String modelo = txf3.getText().trim();
            String version = txf4.getText().trim();
            String pesoStr = txf5.getText().trim();
            String forma = txf6.getText().trim();

            if (serial.isEmpty() || nombre.isEmpty() || modelo.isEmpty() ||
                version.isEmpty() || pesoStr.isEmpty() || forma.isEmpty()) {
                mostrarAlerta("Campos incompletos", "Por favor llena todos los campos antes de editar.");
                return;
            }

            double peso = Double.parseDouble(pesoStr);

            String uso;
            if (Mision.isSelected()) {
                uso = "Misión";
            } else if (Practica.isSelected()) {
                uso = "Práctica";
            } else {
                mostrarAlerta("Uso no seleccionado", "Selecciona si el traje es de Misión o Práctica.");
                return;
            }

            // Actualizar el objeto seleccionado
            seleccionado.setSerial(serial);
            seleccionado.setNombre(nombre);
            seleccionado.setModelo(modelo);
            seleccionado.setVersion(version);
            seleccionado.setPeso(peso);
            seleccionado.setFormaCasco(forma);
            seleccionado.setUso(uso);

            // Refrescar la tabla
            tablaTrajes.refresh();
            limpiarCampos();

        } catch (NumberFormatException e) {
            mostrarAlerta("Error en peso", "El peso debe ser un número (ej: 75.5).");
        }
    }

    /**
     * Maneja el evento del botón "Eliminar".
     * <p>
     * Elimina de la lista (y por tanto de la tabla) el traje
     * actualmente seleccionado.
     *
     * @param event evento de acción generado por el botón.
     */
    @FXML
    void eliminar(ActionEvent event) {
        TrajeRegistro seleccionado = tablaTrajes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Eliminar", "Selecciona un traje en la tabla para eliminar.");
            return;
        }

        listaTrajes.remove(seleccionado);
        limpiarCampos();
    }

    // ================== MÉTODOS DE APOYO ==================

    /**
     * Limpia los campos de texto, la barra de búsqueda
     * y desmarca los RadioButton de uso.
     */
    private void limpiarCampos() {
        txf1.clear();
        txf2.clear();
        txf3.clear();
        txf4.clear();
        txf5.clear();
        txf6.clear();
        buscar.clear();
        Mision.setSelected(false);
        Practica.setSelected(false);
    }

    /**
     * Carga en los campos de texto los datos pertenecientes
     * al traje recibido como parámetro.
     *
     * @param t traje cuyos datos se van a visualizar en el formulario.
     */
    private void cargarEnCampos(TrajeRegistro t) {
        txf1.setText(t.getSerial());
        txf2.setText(t.getNombre());
        txf3.setText(t.getModelo());
        txf4.setText(t.getVersion());
        txf5.setText(String.valueOf(t.getPeso()));
        txf6.setText(t.getFormaCasco());

        if ("Misión".equalsIgnoreCase(t.getUso())) {
            Mision.setSelected(true);
            Practica.setSelected(false);
        } else if ("Práctica".equalsIgnoreCase(t.getUso())) {
            Practica.setSelected(true);
            Mision.setSelected(false);
        } else {
            Mision.setSelected(false);
            Practica.setSelected(false);
        }
    }

    /**
     * Muestra una alerta informativa con el título y mensaje proporcionados.
     *
     * @param titulo  título de la ventana de alerta.
     * @param mensaje contenido del mensaje a mostrar.
     */
    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

package co.edu.poli.vista;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal de la aplicación JavaFX para el
 * módulo de registro de trajes espaciales.
 * <p>
 * Esta clase extiende {@link Application} y se encarga de:
 * <ul>
 *   <li>Inicializar la interfaz gráfica.</li>
 *   <li>Cargar el archivo FXML correspondiente a la vista principal.</li>
 *   <li>Mostrar la ventana (Stage) con la escena configurada.</li>
 * </ul>
 * El archivo FXML {@code ProyectoTrajeespacialFianl.fxml} debe estar
 * ubicado en el mismo paquete que esta clase
 * ({@code co.edu.poli.vista}) dentro del classpath.
 * </p>
 */
public class mainapptrajes extends Application {

    /**
     * Método de entrada de JavaFX que se ejecuta al iniciar la aplicación.
     * <p>
     * Aquí se carga el archivo FXML, se crea la escena y se configura
     * el {@link Stage} principal de la ventana.
     * </p>
     *
     * @param stage ventana principal que proporciona el entorno gráfico
     * @throws Exception si ocurre un problema al cargar el FXML o al
     *                   inicializar la escena
     */
    @Override
    public void start(Stage stage) throws Exception {

        // Carga la vista principal desde el archivo FXML ubicado
        // en el mismo paquete (co.edu.poli.vista).
        Parent root = FXMLLoader.load(
                getClass().getResource("ProyectoTrajeespacialFianl.fxml")
        );

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Registro de Trajes Espaciales");
        stage.show();
    }

    /**
     * Método principal de la aplicación.
     * <p>
     * Llama al método {@link Application#launch(String...)} para
     * iniciar el ciclo de vida de JavaFX.
     * </p>
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        launch(args);
    }
}


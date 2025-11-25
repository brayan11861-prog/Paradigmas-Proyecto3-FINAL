module TrajesEspaciales.RegistroTrajes {

    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    // Exporta el paquete donde está tu Application (mainapptrajes) 
    // y tus controladores si los tienes ahí
    exports co.edu.poli.vista;

    // Si tus controladores están en otro paquete, por ejemplo:
    // package co.edu.poli.controlador;
    // y los usas en FXML con fx:controller="co.edu.poli.controlador.Controlador"
    // entonces también necesitas:
    opens co.edu.poli.controlador to javafx.fxml;
}

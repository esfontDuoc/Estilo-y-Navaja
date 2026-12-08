package cl.estiloynavaja;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage escenario) throws Exception {
        FXMLLoader cargador = new FXMLLoader(
                getClass().getResource("/cl/estiloynavaja/vistas/dashboard.fxml"));
        Scene escena = new Scene(cargador.load(), 1100, 650);
        escena.getStylesheets().add(
                getClass().getResource("/cl/estiloynavaja/estilos/estilo.css").toExternalForm());
        escenario.setTitle("Estilo & Navaja");
        escenario.setScene(escena);
        escenario.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

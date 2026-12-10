package cl.duoc.goldenrichfinal;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("Vehiculo-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1366, 768);
        scene.getStylesheets().add(App.class.getResource("estilos.css").toExternalForm());
        stage.setTitle("Automotora Golden Rich");
        stage.setScene(scene);
        stage.show();
    }
}

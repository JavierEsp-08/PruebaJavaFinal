package cl.duoc.goldenrichfinal.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class VehiculoController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}

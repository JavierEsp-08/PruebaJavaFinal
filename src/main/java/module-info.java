module cl.duoc.goldenrichfinal {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.goldenrichfinal to javafx.fxml;
    exports cl.duoc.goldenrichfinal;
}
module cl.duoc.goldenrichfinal {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.goldenrichfinal to javafx.fxml;
    opens cl.duoc.goldenrichfinal.Controller to javafx.fxml;
    opens cl.duoc.goldenrichfinal.Model to javafx.base, javafx.fxml;

    exports cl.duoc.goldenrichfinal;
    exports cl.duoc.goldenrichfinal.Controller;
    exports cl.duoc.goldenrichfinal.Model;
    exports cl.duoc.goldenrichfinal.Repository;
}
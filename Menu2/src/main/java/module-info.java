module aldrichsystems.menu2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens helensystems.menu2 to javafx.fxml;
    opens helensystems.proyecto1 to javafx.fxml;
    opens helensystems.proyecto2 to javafx.fxml;
    opens helensystems.proyecto3 to javafx.fxml;
    opens helensystems.proyecto4 to javafx.fxml;
    opens helensystems.proyecto5 to javafx.fxml;
    opens helensystems.proyecto6 to javafx.fxml;
    opens helensystems.proyecto7 to javafx.fxml;
    opens helensystems.proyecto8 to javafx.fxml;
    opens helensystems.proyecto9 to javafx.fxml;
    opens helensystems.proyecto10 to javafx.fxml;


    exports helensystems.menu2;
}
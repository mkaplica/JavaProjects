module org.example.lab4 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.lab4 to javafx.fxml;
    exports org.example.lab4;
    exports org.example.lab4.models;
    opens org.example.lab4.models to javafx.fxml;
    exports org.example.lab4.UI;
    opens org.example.lab4.UI to javafx.fxml;
    opens org.example.lab4.programData to javafx.base;
}
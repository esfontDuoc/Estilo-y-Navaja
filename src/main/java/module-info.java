module org.example.barberia {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.barberia to javafx.fxml;
    exports org.example.barberia;
}
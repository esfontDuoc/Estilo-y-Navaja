module cl.estiloynavaja {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports cl.estiloynavaja;
    exports cl.estiloynavaja.modelo;
    opens cl.estiloynavaja to javafx.fxml;
    opens cl.estiloynavaja.controlador to javafx.fxml;
}

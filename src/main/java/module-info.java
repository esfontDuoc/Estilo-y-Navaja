module cl.estiloynavaja {
    requires javafx.controls;
    requires javafx.fxml;

    exports cl.estiloynavaja;
    exports cl.estiloynavaja.modelo;
    opens cl.estiloynavaja to javafx.fxml;
}

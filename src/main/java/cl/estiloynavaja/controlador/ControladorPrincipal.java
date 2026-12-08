package cl.estiloynavaja.controlador;

import cl.estiloynavaja.datos.Conexion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Controlador principal. Aquí se crean las pestañas y sus botones.
public class ControladorPrincipal {
    @FXML
    private BorderPane root;

    @FXML
    public void initialize() {
        root.setCenter(crearPantalla());
    }

    public Parent crearPantalla() {
        TabPane pestañas = new TabPane();
        pestañas.getTabs().add(crearPestana("Clientes", "clientes",
                new String[]{"Nombre", "Telefono"},
                new String[]{"nombre", "telefono"},
                "SELECT id, nombre, telefono FROM clientes"));
        pestañas.getTabs().add(crearPestana("Barberos", "barberos",
                new String[]{"Nombre", "Telefono", "Especialidad"},
                new String[]{"nombre", "telefono", "especialidad"},
                "SELECT id, nombre, telefono, especialidad FROM barberos"));
        pestañas.getTabs().add(crearPestana("Servicios", "servicios",
                new String[]{"Nombre", "Precio", "Duracion"},
                new String[]{"nombre", "precio", "duracion"},
                "SELECT id, nombre, precio, duracion FROM servicios"));
        pestañas.getTabs().add(crearPestana("Horarios y citas", "citas",
                new String[]{"Cliente ID", "Barbero ID", "Servicio ID", "Fecha (AAAA-MM-DD)", "Hora (HH:MM)", "Estado"},
                new String[]{"cliente_id", "barbero_id", "servicio_id", "fecha", "hora", "estado"},
                "SELECT id, cliente_id, barbero_id, servicio_id, fecha, hora, estado FROM citas"));
        return pestañas;
    }

    private Tab crearPestana(String titulo, String tabla, String[] etiquetas,
                             String[] campos, String consulta) {
        VBox principal = new VBox(12);
        principal.setPadding(new Insets(18));

        Label tituloLabel = new Label(titulo);
        tituloLabel.getStyleClass().add("titulo");

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(8);

        List<TextField> entradas = new ArrayList<>();
        for (int i = 0; i < etiquetas.length; i++) {
            Label etiqueta = new Label(etiquetas[i]);
            TextField campo = new TextField();
            campo.setPromptText(etiquetas[i]);
            entradas.add(campo);
            formulario.add(etiqueta, i, 0);
            formulario.add(campo, i, 1);
        }

        TableView<ObservableList<String>> tablaVista = new TableView<>();
        tablaVista.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        List<String> camposTabla = new ArrayList<>();
        camposTabla.add("id");
        for (String campo : campos) camposTabla.add(campo);

        // La primera columna (id) se guarda para poder modificar o eliminar.
        TableColumn<ObservableList<String>, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().get(0)));
        colId.setVisible(false);
        tablaVista.getColumns().add(colId);

        for (int i = 0; i < etiquetas.length; i++) {
            final int posicion = i + 1;
            TableColumn<ObservableList<String>, String> columna = new TableColumn<>(etiquetas[i]);
            columna.setCellValueFactory(d ->
                    new javafx.beans.property.SimpleStringProperty(d.getValue().get(posicion)));
            tablaVista.getColumns().add(columna);
        }

        Button guardar = new Button("Guardar");
        Button modificar = new Button("Modificar");
        Button eliminar = new Button("Eliminar");
        Button limpiar = new Button("Limpiar");
        HBox botones = new HBox(8, guardar, modificar, eliminar, limpiar);
        Label mensaje = new Label("Complete los campos y presione Guardar.");

        Runnable cargarDatos = () -> {
            ObservableList<ObservableList<String>> datos = FXCollections.observableArrayList();
            try (Connection con = Conexion.conectar();
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(consulta)) {
                while (rs.next()) {
                    ObservableList<String> fila = FXCollections.observableArrayList();
                    fila.add(rs.getString(1));
                    for (int j = 0; j < campos.length; j++) {
                        fila.add(rs.getString(j + 2));
                    }
                    datos.add(fila);
                }
                tablaVista.setItems(datos);
                mensaje.setText("Datos cargados correctamente.");
            } catch (SQLException e) {
                mensaje.setText("No se pudieron cargar los datos. Revise MySQL.");
            }
        };

        tablaVista.getSelectionModel().selectedItemProperty().addListener((obs, anterior, fila) -> {
            if (fila != null) {
                for (int i = 0; i < entradas.size(); i++) {
                    entradas.get(i).setText(fila.get(i + 1));
                }
            }
        });

        guardar.setOnAction(e -> {
            for (TextField campo : entradas) {
                if (campo.getText().trim().isEmpty()) {
                    mensaje.setText("Complete todos los campos.");
                    return;
                }
            }
            try {
                StringBuilder sql = new StringBuilder("INSERT INTO " + tabla + " (");
                sql.append(String.join(", ", campos));
                sql.append(") VALUES (");
                sql.append(String.join(", ", java.util.Collections.nCopies(campos.length, "?")));
                sql.append(")");
                try (Connection con = Conexion.conectar();
                     PreparedStatement ps = con.prepareStatement(sql.toString())) {
                    for (int i = 0; i < entradas.size(); i++) {
                        ps.setString(i + 1, entradas.get(i).getText().trim());
                    }
                    ps.executeUpdate();
                }
                mensaje.setText("Registro guardado.");
                limpiarCampos(entradas);
                cargarDatos.run();
            } catch (Exception ex) {
                ex.printStackTrace();
                mensaje.setText("Error al guardar: " + ex.getMessage());
            }
        });

        modificar.setOnAction(e -> {
            ObservableList<String> fila = tablaVista.getSelectionModel().getSelectedItem();
            if (fila == null) {
                mensaje.setText("Seleccione un registro de la tabla.");
                return;
            }
            for (TextField campo : entradas) {
                if (campo.getText().trim().isEmpty()) {
                    mensaje.setText("Complete todos los campos.");
                    return;
                }
            }
            try {
                StringBuilder sql = new StringBuilder("UPDATE " + tabla + " SET ");
                for (int i = 0; i < campos.length; i++) {
                    if (i > 0) sql.append(", ");
                    sql.append(campos[i]).append(" = ?");
                }
                sql.append(" WHERE id = ?");
                try (Connection con = Conexion.conectar();
                     PreparedStatement ps = con.prepareStatement(sql.toString())) {
                    for (int i = 0; i < entradas.size(); i++) {
                        ps.setString(i + 1, entradas.get(i).getText().trim());
                    }
                    ps.setInt(campos.length + 1, Integer.parseInt(fila.get(0)));
                    ps.executeUpdate();
                }
                mensaje.setText("Registro modificado.");
                limpiarCampos(entradas);
                cargarDatos.run();
            } catch (Exception ex) {
                mensaje.setText("No se pudo modificar. Revise los datos.");
            }
        });

        eliminar.setOnAction(e -> {
            ObservableList<String> fila = tablaVista.getSelectionModel().getSelectedItem();
            if (fila == null) {
                mensaje.setText("Seleccione un registro de la tabla.");
                return;
            }
            try (Connection con = Conexion.conectar();
                 PreparedStatement ps = con.prepareStatement("DELETE FROM " + tabla + " WHERE id = ?")) {
                ps.setInt(1, Integer.parseInt(fila.get(0)));
                ps.executeUpdate();
                mensaje.setText("Registro eliminado.");
                limpiarCampos(entradas);
                cargarDatos.run();
            } catch (Exception ex) {
                mensaje.setText("No se pudo eliminar. Puede tener citas relacionadas.");
            }
        });

        limpiar.setOnAction(e -> {
            limpiarCampos(entradas);
            tablaVista.getSelectionModel().clearSelection();
            mensaje.setText("Formulario limpio.");
        });

        principal.getChildren().addAll(tituloLabel, formulario, botones, mensaje, tablaVista);
        VBox.setVgrow(tablaVista, Priority.ALWAYS);
        Tab tab = new Tab(titulo, principal);
        tab.setClosable(false);
        tab.setOnSelectionChanged(e -> {
            if (tab.isSelected()) cargarDatos.run();
        });
        cargarDatos.run();
        return tab;
    }

    private void limpiarCampos(List<TextField> entradas) {
        for (TextField campo : entradas) campo.clear();
    }
}

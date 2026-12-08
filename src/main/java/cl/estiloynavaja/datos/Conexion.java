package cl.estiloynavaja.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Esta clase sirve para conectarse a MySQL.
public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/estilo_navaja";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}

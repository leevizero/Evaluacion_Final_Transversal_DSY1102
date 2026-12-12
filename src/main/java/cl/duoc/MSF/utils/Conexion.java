package cl.duoc.MSF.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/msf_db";
    private static final String USER = "root";
    private static final String PASS = "";

    public Connection getCone() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void cerrarConexion(Connection cone) {
        if (cone != null) {
            try {
                if (!cone.isClosed()) {
                    cone.close();
                }
            } catch (SQLException ex) {
                System.err.println("Error al cerrar la conexión: " + ex.getMessage());
            }
        }
    }
}

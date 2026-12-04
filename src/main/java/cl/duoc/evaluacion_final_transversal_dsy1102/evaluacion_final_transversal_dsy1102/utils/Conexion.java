package cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private Connection cone;

    public Conexion() {
        try {
            String url = "jdbc:mysql://localhost:3306/msf_db";
            String user = "root";
            String pass = "";
            cone = DriverManager.getConnection(url, user, pass);
        } catch (Exception ex) {
            System.err.println( ex.getMessage() );
        }
    }

    public Connection getCone() { return cone; }
}

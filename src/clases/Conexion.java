package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String url = "jdbc:postgresql://172.31.118.11:5432/empresa";
    private static final String user = "usuario";
    private static final String password = "user12345";


    public Connection conectar() throws SQLException {
        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            if (connection != null) {
                System.out.println("Conexión establecida con la base de datos 'empresa'");
            }
            return connection;
        } catch (Exception e) {
            System.err.println("Error al establecer conexión." + e.getMessage());
            throw e;
        }
    }
}

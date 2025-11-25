package model.utils;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static ConexionDB instancia;
    private Connection conexion;
    private ConexionDB() {
        try {
            String url = "jdbc:postgresql://localhost:5432/reserveroom";
            String usuario = "root"; 
            String contraseña = "12345";

            this.conexion = DriverManager.getConnection(url, usuario, contraseña);
            System.out.println(" Conexión a la base de datos establecida.");
        } catch (SQLException e) {
            throw new RuntimeException(" Error al conectar con la base de datos", e);
        }
    }
    public static ConexionDB getInstancia() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }
    public Connection getConexion() {
        return conexion;
    }
}
    


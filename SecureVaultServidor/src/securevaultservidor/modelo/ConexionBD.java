package securevaultservidor.modelo;

import java.util.Properties;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
     private static final Properties properties = new Properties();
    
    static {
        try {
            
            InputStream input = ConexionBD.class.getResourceAsStream("database.properties");
            
            if(input == null){
                throw new RuntimeException("Error: No se encontro el archivo database.properties en el classpath");
            }
            
            properties.load(input);
            
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
    
    public static Connection obtenerConexion () throws SQLException{
        try {
            
            Class.forName(properties.getProperty("db.driver"));
            return DriverManager.getConnection(properties.getProperty("db.url"), properties.getProperty("db.user"), properties.getProperty("db.password"));
            
        } catch (ClassNotFoundException e){
            e.printStackTrace();
            throw new SQLException("No se encontro el driver de conexión MySQL");
            
        }
    }
}

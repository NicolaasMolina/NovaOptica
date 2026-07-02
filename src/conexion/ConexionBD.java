package conexion;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {
   
    private static final String URL =
            "jdbc:mysql://localhost:3306/nova_optica";
    
    private static final String USER = "root";

    private static final String PASSWORD = "your-password-here";

    public static Connection conectar() {
        try {

            Connection conexion = 
                    DriverManager.getConnection(
                        URL,
                        USER,
                        PASSWORD);
            
            System.out.println("Conexión exitosa");
            
            return conexion;

        }
        catch (Exception e) {

            System.out.println(e.getMessage());

            return null;
        }

        }
}
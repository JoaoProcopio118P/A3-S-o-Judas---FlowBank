package DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
 
public class ConexaoBD {
    private static final String URL = "jdbc:postgresql://pg-e7793f1-joaovitordesousaprocopio-b111.e.aivencloud.com:22920/defaultdb?sslmode=require";
    private static final String USERNAME = "avnadmin";
    private static final String PASSWORD = "AVNS_6EMwofOXKQY9j1W1yUe";
    private static final String DRIVER = "org.postgresql.Driver";
    
    public static Connection getConnection() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }
        catch(SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao conectar no Banco!");
            throw new RuntimeException(e);
        }
        catch(ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null,
                    "Erro do Driver");
            throw new RuntimeException(ex);
        }
    }
}
package Interface;

import DataBase.ConexaoBD;
import java.awt.Color;
import java.sql.Connection;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        com.formdev.flatlaf.FlatDarkLaf.setup();
        
        UIManager.put("Component.arc", 15); // arredondamento
        UIManager.put("Button.arc", 15);
        UIManager.put("TextComponent.arc", 10);
        
        Connection conn = null;
        conn = ConexaoBD.getConnection();
        JOptionPane.showMessageDialog(null, "Conexão Estabelecida com Sucesso!");
        
        java.awt.EventQueue.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}
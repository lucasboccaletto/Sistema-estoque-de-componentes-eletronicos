package br.com.estoque.infra;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoFactory {

    // Se estiver usando Windows, o caminho pode ser assim: "jdbc:h2:~/estoque_db"
    private static final String URL = "jdbc:h2:~/estoque_v2"; 
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection obterConexao() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar: " + e.getMessage());
        }
    }
}
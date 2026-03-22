package br.com.estoque.teste;

import java.sql.Connection;
import java.sql.Statement;
import br.com.estoque.infra.ConexaoFactory;

public class SetupBanco {

    public static void main(String[] args) {
        try {
            Connection conn = ConexaoFactory.obterConexao();
            Statement st = conn.createStatement();
            
            // 1. Apaga a versão antiga se existir (Cuidado em produção!)
            st.execute("DROP TABLE IF EXISTS historico_movimentacoes");

            // 2. Cria a tabela de Histórico
            // id_componente: É o link com a outra tabela (Foreign Key)
            String sql = "CREATE TABLE historico_movimentacoes (" +
                         "id INT AUTO_INCREMENT PRIMARY KEY, " +
                         "id_componente INT, " +
                         "data_hora TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                         "tipo_movimento VARCHAR(50), " + // 'ENTRADA', 'SAIDA', 'CADASTRO'
                         "quantidade INT, " +
                         "motivo VARCHAR(255)" +
                         ")";
            
            st.execute(sql);
            System.out.println("SUCESSO: Tabela 'historico_movimentacoes' criada!");
            conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
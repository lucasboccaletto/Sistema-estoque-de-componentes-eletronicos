package br.com.estoque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import br.com.estoque.dominio.Capacitor;
import br.com.estoque.dominio.Componente;
import br.com.estoque.dominio.Movimentacao;
import br.com.estoque.dominio.Resistor;
import br.com.estoque.infra.ConexaoFactory;

public class ComponenteDAO {

    // --- 1. SALVAR (CREATE) ---
    public void salvar(Componente c) {
        String sql = "INSERT INTO componentes "
                + "(tipo, nome, preco_custo, quantidade, resistencia, potencia, capacitancia, tensao_maxima) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = ConexaoFactory.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, c.getClass().getSimpleName());
            ps.setString(2, c.getNome());
            ps.setDouble(3, c.getPrecoCusto());
            ps.setInt(4, c.getQuantidade());

            if (c instanceof Resistor) {
                Resistor r = (Resistor) c;
                ps.setDouble(5, r.getResistencia());
                ps.setDouble(6, r.getPotenciaMaxima());
                ps.setNull(7, Types.DOUBLE); 
                ps.setNull(8, Types.DOUBLE); 
            } else if (c instanceof Capacitor) {
                Capacitor cap = (Capacitor) c;
                ps.setNull(5, Types.DOUBLE);
                ps.setNull(6, Types.DOUBLE);
                ps.setDouble(7, cap.getCapacitancia());
                ps.setDouble(8, cap.getTensaoMaxima());
            }

            ps.execute();
            ps.close();
            conn.close();
            System.out.println("DAO: Salvo com sucesso!");
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar: " + e.getMessage());
        }
    }

    // --- 2. LISTAR TODOS (READ) ---
    public List<Componente> listarTodos() {
        // Chama o método interno sem parâmetros (pois não tem ?)
        return buscarNoBancoInternal("SELECT * FROM componentes");
    }

    // --- 3. BUSCAR POR NOME (SEARCH) ---
    public List<Componente> buscarPorNome(String termo) {
        String sql = "SELECT * FROM componentes WHERE LOWER(nome) LIKE LOWER(?) OR LOWER(tipo) LIKE LOWER(?)";
        
        // CORREÇÃO AQUI: Passamos o termo DUAS VEZES.
        // Uma vez para o nome, outra vez para o tipo.
        String busca = "%" + termo + "%";
        return buscarNoBancoInternal(sql, busca, busca);
    }

    // --- MÉTODOS INTERNO DE BUSCA (Reutilizável) ---
    private List<Componente> buscarNoBancoInternal(String sql, String... parametros) {
        List<Componente> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoFactory.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql);
            
            // Loop simples e corrigido: Preenche cada ? com o parâmetro correspondente
            for (int i = 0; i < parametros.length; i++) {
                ps.setString(i + 1, parametros[i]);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String tipo = rs.getString("tipo");
                String nome = rs.getString("nome");
                double preco = rs.getDouble("preco_custo");
                int qtd = rs.getInt("quantidade");

                Componente c = null;

                if (tipo.equals("Resistor")) {
                    double ohms = rs.getDouble("resistencia");
                    double watts = rs.getDouble("potencia");
                    c = new Resistor(nome, preco, qtd, "THT", ohms, watts);
                } else if (tipo.equals("Capacitor")) {
                    double farads = rs.getDouble("capacitancia");
                    double volts = rs.getDouble("tensao_maxima");
                    c = new Capacitor(nome, preco, qtd, "THT", farads, volts);
                }

                if (c != null) {
                    c.setId(id);
                    lista.add(c);
                }
            }
            rs.close(); ps.close(); conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar: " + e.getMessage());
        }
        return lista;
    }

    // --- 4. ATUALIZAR ESTOQUE (UPDATE) ---
    public void atualizarEstoque(int id, int novaQtd, int qtdAtual, String motivo) {
        String sql = "UPDATE componentes SET quantidade = ? WHERE id = ?";
        
        try {
            Connection conn = ConexaoFactory.obterConexao();
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, novaQtd);
            ps.setInt(2, id);
            ps.execute();
            ps.close();
            
            int diferenca = novaQtd - qtdAtual;
            String tipoMovimento = (diferenca > 0) ? "ENTRADA" : "SAIDA";
            
            registrarHistorico(conn, id, tipoMovimento, Math.abs(diferenca), motivo);
            
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar: " + e.getMessage());
        }
    }

    private void registrarHistorico(Connection conn, int idComponente, String tipo, int qtd, String motivo) throws SQLException {
        String sql = "INSERT INTO historico_movimentacoes (id_componente, tipo_movimento, quantidade, motivo) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idComponente);
        ps.setString(2, tipo);
        ps.setInt(3, qtd);
        ps.setString(4, motivo);
        ps.execute();
        ps.close();
    }

    // --- 5. LER HISTÓRICO ---
    public List<Movimentacao> listarHistorico(int idComponente) {
        List<Movimentacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM historico_movimentacoes WHERE id_componente = ? ORDER BY data_hora DESC";
        
        try {
            Connection conn = ConexaoFactory.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idComponente);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                Timestamp ts = rs.getTimestamp("data_hora");
                LocalDateTime data = ts.toLocalDateTime();
                String tipo = rs.getString("tipo_movimento");
                int qtd = rs.getInt("quantidade");
                String motivo = rs.getString("motivo");
                
                lista.add(new Movimentacao(data, tipo, qtd, motivo));
            }
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao ler histórico: " + e.getMessage());
        }
        return lista;
    }

    // --- 6. DELETAR ---
    public void deletar(int id) {
        String sql = "DELETE FROM componentes WHERE id = ?";
        try {
            Connection conn = ConexaoFactory.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar: " + e.getMessage());
        }
    }
}
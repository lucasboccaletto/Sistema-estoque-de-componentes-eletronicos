package br.com.estoque.tela;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import br.com.estoque.dao.ComponenteDAO;
import br.com.estoque.dominio.Capacitor;
import br.com.estoque.dominio.Componente;
import br.com.estoque.dominio.Movimentacao;
import br.com.estoque.dominio.Resistor;

public class TelaEstoque extends JFrame {

    private DefaultTableModel modelo;
    private JTable tabela;
    private ComponenteDAO dao = new ComponenteDAO();

    // --- CAMPOS DE CADASTRO ---
    private JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Resistor", "Capacitor"});
    private JTextField txtNome = new JTextField();
    private JTextField txtPreco = new JTextField();
    private JTextField txtQtd = new JTextField();
    private JTextField txtCampoExtra1 = new JTextField(); 
    private JTextField txtCampoExtra2 = new JTextField(); 
    
    // Labels dinâmicos
    private JLabel lblExtra1 = new JLabel("Resistência (Ohms):");
    private JLabel lblExtra2 = new JLabel("Potência (Watts):");
    
    // --- CAMPOS DE BUSCA E TOTAL ---
    private JTextField txtBusca = new JTextField(15);
    private JLabel lblTotalPatrimonio = new JLabel("Total: R$ 0.00");

    public TelaEstoque() {
        super("Sistema de Estoque Completo - Engenharia");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // =================================================================================
        // 1. PAINEL NORTE (Formulário de Cadastro)
        // =================================================================================
        JPanel painelForm = new JPanel(new GridLayout(4, 4, 10, 10));
        painelForm.setBorder(BorderFactory.createTitledBorder("Novo Componente"));

        painelForm.add(new JLabel("Tipo de Peça:")); painelForm.add(cmbTipo);
        painelForm.add(new JLabel("Nome / Descrição:")); painelForm.add(txtNome);
        painelForm.add(new JLabel("Preço Custo (R$):")); painelForm.add(txtPreco);
        painelForm.add(new JLabel("Quantidade Inicial:")); painelForm.add(txtQtd);
        painelForm.add(lblExtra1); painelForm.add(txtCampoExtra1);
        painelForm.add(lblExtra2); painelForm.add(txtCampoExtra2);

        JButton btnSalvar = new JButton("CADASTRAR");
        btnSalvar.setBackground(new Color(200, 255, 200)); // Verde Claro
        painelForm.add(new JLabel("")); // Espaço vazio para alinhar
        painelForm.add(btnSalvar);
        
        add(painelForm, BorderLayout.NORTH);

        // =================================================================================
        // 2. PAINEL CENTRAL (Busca + Tabela)
        // =================================================================================
        JPanel painelCentral = new JPanel(new BorderLayout());
        
        // --- Barra de Busca ---
        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBusca.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        painelBusca.add(new JLabel("Filtrar por Nome:"));
        painelBusca.add(txtBusca);
        
        JButton btnBuscar = new JButton("Buscar");
        JButton btnLimpar = new JButton("X");
        btnLimpar.setBackground(Color.RED);
        btnLimpar.setForeground(Color.WHITE);
        
        painelBusca.add(btnBuscar);
        painelBusca.add(btnLimpar);
        painelCentral.add(painelBusca, BorderLayout.NORTH);

        // --- Tabela ---
        String[] colunas = {"ID", "Tipo", "Nome", "R$", "Qtd", "Detalhe 1", "Detalhe 2"};
        modelo = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modelo);

        // --- Renderizador Colorido (Vermelho se < 5, Amarelo se < 15) ---
        tabela.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                try {
                    Object valorQtd = table.getValueAt(row, 4); // Coluna da Quantidade
                    int qtd = Integer.parseInt(valorQtd.toString());

                    if (qtd < 5) {
                        c.setBackground(new Color(255, 180, 180)); // Vermelho (Crítico)
                    } else if (qtd < 15) {
                        c.setBackground(new Color(255, 255, 180)); // Amarelo (Atenção)
                    } else {
                        c.setBackground(Color.WHITE); // Normal
                    }
                    
                    if (isSelected) {
                        c.setBackground(new Color(184, 207, 229)); // Azul seleção padrão
                    }
                } catch (Exception e) {
                    c.setBackground(Color.WHITE);
                }
                return c;
            }
        });

        painelCentral.add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(painelCentral, BorderLayout.CENTER);

        // =================================================================================
        // 3. PAINEL SUL (Botões de Ação e Total)
        // =================================================================================
        JPanel painelSul = new JPanel(new BorderLayout());
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnBaixar = new JButton("Usar/Baixar Estoque");
        btnBaixar.setBackground(new Color(200, 200, 255)); // Azul Claro
        
        JButton btnHistorico = new JButton("Ver Histórico");
        btnHistorico.setBackground(Color.ORANGE);

        JButton btnExcluir = new JButton("Excluir Item");
        btnExcluir.setBackground(new Color(255, 200, 200)); // Vermelho Claro

        painelBotoes.add(btnBaixar);
        painelBotoes.add(btnHistorico);
        painelBotoes.add(btnExcluir);

        lblTotalPatrimonio.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotalPatrimonio.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));

        painelSul.add(painelBotoes, BorderLayout.WEST);
        painelSul.add(lblTotalPatrimonio, BorderLayout.EAST);
        add(painelSul, BorderLayout.SOUTH);

        // =================================================================================
        // 4. LÓGICA E EVENTOS
        // =================================================================================
        
        // Mudar Labels (Resistor vs Capacitor)
        cmbTipo.addActionListener(e -> {
            if (cmbTipo.getSelectedItem().equals("Resistor")) {
                lblExtra1.setText("Resistência (Ohms):");
                lblExtra2.setText("Potência (Watts):");
            } else {
                lblExtra1.setText("Capacitância (uF):");
                lblExtra2.setText("Tensão Máx (V):");
            }
        });

        // Botão Salvar
        btnSalvar.addActionListener(e -> salvar());

        // Botão Buscar
        btnBuscar.addActionListener(e -> buscarNoBanco(txtBusca.getText()));
        
        // Botão Limpar Busca
        btnLimpar.addActionListener(e -> {
            txtBusca.setText("");
            atualizarTabela();
        });

        // Botão Excluir
        btnExcluir.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um item para excluir!");
                return;
            }
            int id = Integer.parseInt(tabela.getValueAt(linha, 0).toString());
            if (JOptionPane.showConfirmDialog(this, "Tem certeza?") == JOptionPane.YES_OPTION) {
                dao.deletar(id);
                atualizarTabela();
            }
        });

        // Botão Baixar Estoque (Com Motivo para o Histórico)
        btnBaixar.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um item!");
                return;
            }
            int id = Integer.parseInt(tabela.getValueAt(linha, 0).toString());
            int qtdAtual = Integer.parseInt(tabela.getValueAt(linha, 4).toString());
            
            String qtdStr = JOptionPane.showInputDialog("Estoque atual: " + qtdAtual + "\nQuantos foram usados?");
            if (qtdStr == null) return;
            
            String motivo = JOptionPane.showInputDialog("Qual o motivo? (ex: Projeto X, Venda, Defeito)");
            if (motivo == null || motivo.trim().isEmpty()) motivo = "Sem motivo informado";

            try {
                int usados = Integer.parseInt(qtdStr);
                int novaQtd = qtdAtual - usados;
                if (novaQtd < 0) {
                    JOptionPane.showMessageDialog(this, "Erro: Estoque não pode ficar negativo!");
                } else {
                    // Chama o DAO passando os 4 parâmetros para gerar histórico
                    dao.atualizarEstoque(id, novaQtd, qtdAtual, motivo);
                    atualizarTabela(); // Recarrega para mostrar a nova quantidade e cor
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite apenas números válidos.");
            }
        });

        // Botão Ver Histórico
        btnHistorico.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um item para ver o histórico!");
                return;
            }
            int id = Integer.parseInt(tabela.getValueAt(linha, 0).toString());
            String nome = tabela.getValueAt(linha, 2).toString();

            List<Movimentacao> lista = dao.listarHistorico(id);
            StringBuilder sb = new StringBuilder("Histórico de: " + nome + "\n\n");
            
            if (lista.isEmpty()) {
                sb.append("Nenhuma movimentação registrada.");
            } else {
                for (Movimentacao m : lista) {
                    sb.append(m.toString()).append("\n--------------------------\n");
                }
            }

            JTextArea area = new JTextArea(sb.toString());
            area.setRows(15);
            area.setColumns(40);
            area.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Rastreabilidade", JOptionPane.PLAIN_MESSAGE);
        });

        // Inicializa a tabela ao abrir
        atualizarTabela();
        setVisible(true);
    }

    // --- MÉTODOS AUXILIARES ---

    private void salvar() {
        try {
            String nome = txtNome.getText();
            double preco = Double.parseDouble(txtPreco.getText().replace(",", "."));
            int qtd = Integer.parseInt(txtQtd.getText());
            double v1 = Double.parseDouble(txtCampoExtra1.getText().replace(",", "."));
            double v2 = Double.parseDouble(txtCampoExtra2.getText().replace(",", "."));

            Componente novo;
            if (cmbTipo.getSelectedItem().equals("Resistor")) {
                novo = new Resistor(nome, preco, qtd, "THT", v1, v2);
            } else {
                novo = new Capacitor(nome, preco, qtd, "THT", v1, v2);
            }
            dao.salvar(novo);
            JOptionPane.showMessageDialog(this, "Cadastrado com Sucesso!");
            atualizarTabela();
            
            // Limpa campos
            txtNome.setText(""); txtPreco.setText(""); txtQtd.setText("");
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: Verifique os números.");
        }
    }

    private void atualizarTabela() {
        // Se não tem busca, lista tudo
        buscarNoBanco("");
    }

    private void buscarNoBanco(String termo) {
        modelo.setRowCount(0); // Limpa tabela visual
        List<Componente> lista;
        
        if (termo.isEmpty()) {
            lista = dao.listarTodos();
        } else {
            lista = dao.buscarPorNome(termo);
        }

        double total = 0;

        for (Componente c : lista) {
            total += (c.getQuantidade() * c.getPrecoCusto());
            
            String d1 = "", d2 = "";
            if (c instanceof Resistor) {
                d1 = ((Resistor)c).getResistencia() + " Ohms";
                d2 = ((Resistor)c).getPotenciaMaxima() + " W";
            } else if (c instanceof Capacitor) {
                d1 = ((Capacitor)c).getCapacitancia() + " uF";
                d2 = ((Capacitor)c).getTensaoMaxima() + " V";
            }
            
            modelo.addRow(new Object[]{
                c.getId(),
                c.getClass().getSimpleName(),
                c.getNome(),
                c.getPrecoCusto(),
                c.getQuantidade(),
                d1,
                d2
            });
        }
        lblTotalPatrimonio.setText("Total: R$ " + String.format("%.2f", total));
    }
}
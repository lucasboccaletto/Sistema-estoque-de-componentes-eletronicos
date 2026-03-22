package br.com.estoque.dominio;

public abstract class Componente {
    protected int id; // NOVO CAMPO
    protected String nome;
    protected double precoCusto;
    protected int quantidade;
    protected String encapsulamento;

    public Componente(String nome, double precoCusto, int quantidade, String encapsulamento) {
        this.nome = nome;
        this.precoCusto = precoCusto;
        this.quantidade = quantidade;
        this.encapsulamento = encapsulamento;
    }
    
    // Set ID (usado pelo DAO)
    public void setId(int id) { this.id = id; }
    public int getId() { return id; }

    public String getNome() { return nome; }
    public double getPrecoCusto() { return precoCusto; }
    public int getQuantidade() { return quantidade; }
    public String getEncapsulamento() { return encapsulamento; }
}
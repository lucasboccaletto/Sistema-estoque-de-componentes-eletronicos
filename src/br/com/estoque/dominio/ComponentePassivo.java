package br.com.estoque.dominio;

// extends Componente: Herança! Puxa tudo o que o pai tem.
public abstract class ComponentePassivo extends Componente {

    protected String encapsulamento; // Ex: "0805", "Axial"

    // O construtor do filho precisa receber os dados para passar pro pai
    public ComponentePassivo(String nome, double precoCusto, int quantidade, String encapsulamento) {
        super(nome, precoCusto, quantidade, encapsulamento); // super: Chama o construtor da classe Componente
        this.encapsulamento = encapsulamento;
    }

    public String getEncapsulamento() { return encapsulamento; }
    public void setEncapsulamento(String encapsulamento) { this.encapsulamento = encapsulamento; }
}
package br.com.estoque.dominio;

public class Capacitor extends Componente { // Note que ele estende Componente (ou ComponentePassivo se vc criou)

    private double capacitancia;
    private double tensaoMaxima;

    public Capacitor(String nome, double precoCusto, int quantidade, String encapsulamento, double capacitancia, double tensaoMaxima) {
        super(nome, precoCusto, quantidade, encapsulamento);
        this.capacitancia = capacitancia;
        this.tensaoMaxima = tensaoMaxima;
    }

    // --- GETTERS (Métodos de Leitura Obrigatórios) ---
    public double getCapacitancia() {
        return capacitancia;
    }

    public double getTensaoMaxima() {
        return tensaoMaxima;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + capacitancia + "uF | " + tensaoMaxima + "V";
    }
}
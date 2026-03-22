package br.com.estoque.dominio;

public class Resistor extends Componente {

    private double resistencia;
    private double potenciaMaxima;

    public Resistor(String nome, double precoCusto, int quantidade, String encapsulamento, double resistencia, double potenciaMaxima) {
        super(nome, precoCusto, quantidade, encapsulamento);
        this.resistencia = resistencia;
        this.potenciaMaxima = potenciaMaxima;
    }

    // --- GETTERS (Métodos de Leitura Obrigatórios) ---
    public double getResistencia() {
        return resistencia;
    }

    public double getPotenciaMaxima() {
        return potenciaMaxima;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + resistencia + " Ohms | " + potenciaMaxima + "W";
    }
}
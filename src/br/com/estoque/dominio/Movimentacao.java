package br.com.estoque.dominio;

import java.time.LocalDateTime;

public class Movimentacao {
    private LocalDateTime dataHora;
    private String tipo; // "SAIDA", "ENTRADA"
    private int quantidade;
    private String motivo;

    public Movimentacao(LocalDateTime dataHora, String tipo, int quantidade, String motivo) {
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.motivo = motivo;
    }

    @Override
    public String toString() {
        // Formatação bonita: 09/02 21:30 - SAIDA - 5 un - Motivo
        return dataHora.getDayOfMonth() + "/" + dataHora.getMonthValue() + " " +
               dataHora.getHour() + ":" + dataHora.getMinute() + " - " + 
               tipo + " (" + quantidade + ") - " + motivo;
    }
}
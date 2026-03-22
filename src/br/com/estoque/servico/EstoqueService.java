package br.com.estoque.servico;

import java.util.ArrayList;
import java.util.List;
import br.com.estoque.dominio.Componente;

public class EstoqueService {

    private List<Componente> listaComponentes;

    public EstoqueService() {
        this.listaComponentes = new ArrayList<>();
    }

    public void adicionar(Componente c) {
        if (c != null) {
            listaComponentes.add(c);
            System.out.println("Adicionado: " + c.getNome());
        }
    }

    public void listarTodos() {
        for (Componente item : listaComponentes) {
            System.out.println(item.toString());
        }
    }

    public double calcularValorTotalPatrimonio() {
        double total = 0;
        for (Componente item : listaComponentes) {
            total += (item.getPrecoCusto() * item.getQuantidade());
        }
        return total;
    }
}
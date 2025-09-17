package ex_05;

import java.util.Arrays;

public class Estoque {

    private String produto;
    private int[] quantidades; // Vetor para as quantidades de 5 lotes

    public Estoque() {
        this.produto = "Produto Desconhecido";
        this.quantidades = new int[5]; // Java inicializa int[] com 0
    }

    public Estoque(String produto, int[] quantidades) {
        this.produto = produto;
        this.quantidades = quantidades;
    }

    public void imprimirEstoque() {
        System.out.println("Produto: " + this.produto);
        System.out.println("Quantidades por lote: " + Arrays.toString(this.quantidades));
    }

    public int calcularTotalEstoque() {
        int total = 0;
        for (int quantidadeLote : this.quantidades) {
            total += quantidadeLote;
        }
        return total;
    }

    public boolean verificarDisponibilidade(int quantidadeMinima) {
        for (int quantidadeLote : this.quantidades) {
            if (quantidadeLote > quantidadeMinima) {
                return true; // Encontrou um lote, já pode retornar true
            }
        }
        // Se o loop terminar, nenhum lote atendeu à condição
        return false;
    }
}
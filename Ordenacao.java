package Atividades;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Produto {
    private String nome;
    private int vendas; 

    public Produto(String nome, int vendas) {
        this.nome = nome;
        this.vendas = vendas;
    }

    public int getVendas() {
        return vendas;
    }

    @Override
    public String toString() {
        return nome + " (" + vendas + " vendas)";
    }
}

public class Ordenacao {

    /**
     * Implementa o algoritmo Bubble Sort para ordenar a lista de produtos de 
     * forma decrescente com base no número de vendas.
     * @param lista A lista de produtos a ser ordenada.
     */
    public static void bubbleSortDecrescente(List<Produto> lista) {
        int n = lista.size();
        
        for (int i = 0; i < n - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (lista.get(j).getVendas() < lista.get(j + 1).getVendas()) {
                    // Troca lista[j] e lista[j+1]
                    Produto temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                    trocou = true;
                }
            }
            
            if (!trocou) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>(Arrays.asList(
            new Produto("Headset Gamer", 150),
            new Produto("Placa de Vídeo RTX 4090", 50),
            new Produto("Monitor 144Hz", 250),
            new Produto("Mouse Pad Extra Grande", 300),
            new Produto("Teclado Mecânico RGB", 100)
        ));
        
        System.out.println("10. Implementação de Bubble Sort (Decrescente):");
        System.out.println("   Lista de Produtos (Original):\n" + produtos);

        bubbleSortDecrescente(produtos);

        System.out.println("\n   Lista de Produtos (Ordenada por Vendas - Decrescente):");
        System.out.println("   (Os mais vendidos aparecem primeiro)");
        System.out.println(produtos);
    }
}
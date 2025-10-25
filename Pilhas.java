package Atividades;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Pilhas {

    /**
     
     * @param expressao A string contendo a expressão a ser verificada.
     * @return true se a expressão estiver balanceada, false caso contrário.
     */
    public static boolean verificarBalanceamentoParenteses(String expressao) {
        Stack<Character> pilha = new Stack<>();
        
        for (char caractere : expressao.toCharArray()) {
            if (caractere == '(') {
                pilha.push(caractere);
            } else if (caractere == ')') {
                
                if (pilha.isEmpty()) {
                    return false;
                }
                pilha.pop(); 
            }
        }
        
        
        return pilha.isEmpty();
    }

   
    /**
     * Utiliza uma pilha para inverter a ordem dos elementos de uma lista.
     * @param listaOriginal A lista a ser invertida.
     * @return Uma nova lista com os elementos em ordem inversa.
     */
    public static <T> List<T> inverterComPilha(List<T> listaOriginal) {
        Stack<T> pilha = new Stack<>();

       
        for (T elemento : listaOriginal) {
            pilha.push(elemento);
        }

        List<T> listaInvertida = new ArrayList<>();

        while (!pilha.isEmpty()) {
            listaInvertida.add(pilha.pop());
        }

        return listaInvertida;
    }

    public static void main(String[] args) {
        String exp1 = "((a+b)*(c-d))"; 
        String exp2 = "((a+b)*(c-d)";   
        String exp3 = "a+b)(";          
        
        System.out.println("4. Verificação de Expressões (Parênteses Balanceados):");
        System.out.println("   Expressão 1 ('" + exp1 + "') está balanceada? " + verificarBalanceamentoParenteses(exp1));
        System.out.println("   Expressão 2 ('" + exp2 + "') está balanceada? " + verificarBalanceamentoParenteses(exp2));
        System.out.println("   Expressão 3 ('" + exp3 + "') está balanceada? " + verificarBalanceamentoParenteses(exp3));

        List<String> produtos = new ArrayList<>(List.of("Produto A", "Produto B", "Produto C", "Produto D"));
        List<String> produtosInvertidos = inverterComPilha(produtos);
        System.out.println("\n5. Inversão com Pilha:");
        System.out.println("   Produtos Originais:            " + produtos);
        System.out.println("   Produtos Invertidos (com Pilha): " + produtosInvertidos);
    }
}
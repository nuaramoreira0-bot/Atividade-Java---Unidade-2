package Atividades;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Listas {

    
    /**
     * Inverte os elementos de uma lista.
     * @param listaOriginal A lista a ser invertida.
     * @return Uma nova lista com os elementos em ordem inversa.
     */
    public static <T> List<T> inverterLista(List<T> listaOriginal) {
        List<T> listaInvertida = new ArrayList<>();
        int tamanho = listaOriginal.size();
        
        
        for (int i = tamanho - 1; i >= 0; i--) {
            listaInvertida.add(listaOriginal.get(i));
        }
        return listaInvertida;
    }

    
    /**
     * Remove elementos duplicados de uma lista, mantendo a ordem de primeira ocorrência.
     * @param listaComDuplicados A lista contendo possíveis duplicatas.
     * @return 
     */
    public static <T> List<T> removerDuplicados(List<T> listaComDuplicados) {
        List<T> listaSemDuplicados = new ArrayList<>();
        
        for (T elemento : listaComDuplicados) {
            
            if (!listaSemDuplicados.contains(elemento)) {
                listaSemDuplicados.add(elemento);
            }
        }
        return listaSemDuplicados;
        
        
    }

    
    /**
     * Mescla duas listas intercalando seus elementos.
     * @param lista1 A primeira lista de elementos.
     * @param lista2 A segunda lista de elementos.
     * @return Uma nova lista com os elementos das duas listas intercalados.
     */
    public static <T> List<T> mesclarListasIntercaladas(List<T> lista1, List<T> lista2) {
        List<T> listaMesclada = new ArrayList<>();
        int tamanhoMax = Math.max(lista1.size(), lista2.size());

        for (int i = 0; i < tamanhoMax; i++) {
            
            if (i < lista1.size()) {
                listaMesclada.add(lista1.get(i));
            }
            
            if (i < lista2.size()) {
                listaMesclada.add(lista2.get(i));
            }
        }
        return listaMesclada;
    }

    public static void main(String[] args) {
   
        List<String> tarefas = Arrays.asList("Comprar pão", "Estudar Java", "Pagar contas", "Academia");
        List<String> tarefasInvertidas = inverterLista(tarefas);
        System.out.println("1. Inversão de Lista:");
        System.out.println("   Lista Original:  " + tarefas);
        System.out.println("   Lista Invertida: " + tarefasInvertidas);

        
        List<String> usuarios = new ArrayList<>(Arrays.asList("Alice", "Bob", "Alice", "Charlie", "Bob", "Alice"));
        List<String> usuariosUnicos = removerDuplicados(usuarios);
        System.out.println("\n2. Remoção de Elementos Duplicados:");
        System.out.println("   Usuários (com duplicatas):   " + usuarios);
        System.out.println("   Usuários (sem duplicatas):   " + usuariosUnicos);

        
        List<String> convidadosA = Arrays.asList("João", "Maria", "Pedro");
        List<String> convidadosB = Arrays.asList("Ana", "Carlos", "Sofia", "Lucas");
        List<String> convidadosMesclados = mesclarListasIntercaladas(convidadosA, convidadosB);
        System.out.println("\n3. Mesclar Listas (Intercalando):");
        System.out.println("   Lista Convidados A: " + convidadosA);
        System.out.println("   Lista Convidados B: " + convidadosB);
        System.out.println("   Listas Mescladas:   " + convidadosMesclados);
    }
}
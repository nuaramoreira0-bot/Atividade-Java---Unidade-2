package Atividades;
import java.util.LinkedList;
import java.util.Queue;

public class Filas {


    public static void simularFilaDeAtendimento() {
        Queue<String> filaDeAtendimento = new LinkedList<>();

        System.out.println("6 & 7. Simulação de Fila de Espera (FIFO)");
        System.out.println("----------------------------------------");
        System.out.println(">> Clientes chegando (Ordem de Chegada):");
        filaDeAtendimento.offer("Paciente 1: Alice");
        System.out.println("   Adicionado: Alice");
        filaDeAtendimento.offer("Cliente 2: Bob");
        System.out.println("   Adicionado: Bob");
        filaDeAtendimento.offer("Cliente 3: Charlie");
        System.out.println("   Adicionado: Charlie");

        System.out.println("\n   Fila atual de espera: " + filaDeAtendimento);
        String proximoPaciente = filaDeAtendimento.peek();
        System.out.println("\n   Próximo a ser atendido (peek): " + proximoPaciente);
        System.out.println("   Fila após peek (inalterada):  " + filaDeAtendimento);
        System.out.println("\n>> Iniciando Atendimentos (Ordem de Saída):");
        
        String atendido1 = filaDeAtendimento.poll();
        System.out.println("   1º Atendido: " + atendido1);
        
        String atendido2 = filaDeAtendimento.poll();
        System.out.println("   2º Atendido: " + atendido2);

    
        filaDeAtendimento.offer("Cliente 4: David");
        System.out.println("\n   Novo cliente chega (David). Fila: " + filaDeAtendimento);

    
        String atendido3 = filaDeAtendimento.poll();
        System.out.println("   3º Atendido: " + atendido3);
        
        String atendido4 = filaDeAtendimento.poll();
        System.out.println("   4º Atendido: " + atendido4);

        System.out.println("\n   A fila está vazia? " + filaDeAtendimento.isEmpty());
    }

    public static void main(String[] args) {
        simularFilaDeAtendimento();
    }
}
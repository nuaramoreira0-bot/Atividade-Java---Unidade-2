package Atividades;
import java.util.HashMap;
import java.util.Map;

public class Maps {

   
    /**
     * Conta a frequência de cada palavra em uma frase, ignorando pontuação e case.
     * @param frase A string de texto a ser analisada.
     * @return Um HashMap onde a chave é a palavra (String) e o valor é a frequência (Integer).
     */
    public static Map<String, Integer> contarFrequenciaPalavras(String frase) {
        String fraseLimpa = frase.toLowerCase().replaceAll("[.,;!?\\(\\)]", "");
        String[] palavras = fraseLimpa.split("\\s+");
        
        Map<String, Integer> contagem = new HashMap<>();

        for (String palavra : palavras) {
            if (palavra.isEmpty()) {
                continue;
            }
            contagem.put(palavra, contagem.getOrDefault(palavra, 0) + 1);
        }
        return contagem;
    }

    /**
     * Mescla dois HashMaps. Se houver conflito de chave, o valor do mapa2 prevalece
     * (sobrescreve o valor do mapa1).
     * @param mapa1 O mapa base.
     * @param mapa2 O mapa a ser mesclado.
     * @return Um novo HashMap contendo a união dos elementos.
     */
    public static <K, V> Map<K, V> mesclarMapas(Map<K, V> mapa1, Map<K, V> mapa2) {
        Map<K, V> mapaMesclado = new HashMap<>(mapa1);

        for (Map.Entry<K, V> entry : mapa2.entrySet()) {
            K chave = entry.getKey();
            V valor = entry.getValue();
            if (mapaMesclado.containsKey(chave)) {
                System.out.println("   [CONFLITO] Chave '" + chave + "' encontrada. Sobrescrevendo valor de '" + mapaMesclado.get(chave) + "' para '" + valor + "'.");
            }
            
            mapaMesclado.put(chave, valor);
        }
        return mapaMesclado;
    }

    public static void main(String[] args) {
        String artigo = "A tecnologia é crucial. A tecnologia avança rápido, mas a ética deve acompanhar a tecnologia.";
        Map<String, Integer> frequencia = contarFrequenciaPalavras(artigo);
        System.out.println("8. Contagem de Palavras (HashMap):");
        System.out.println("   Artigo: '" + artigo + "'");
        System.out.println("   Frequência: " + frequencia);
        
        Map<Integer, String> inventarioA = new HashMap<>();
        inventarioA.put(101, "Monitor 24'");
        inventarioA.put(102, "Teclado Mecânico");
        inventarioA.put(103, "Mouse Gamer");

        Map<Integer, String> inventarioB = new HashMap<>();
        inventarioB.put(102, "Teclado Compacto"); 
        inventarioB.put(104, "Webcam HD");
        inventarioB.put(105, "Fone de Ouvido");

        System.out.println("\n9. Mesclar Mapas (HashMap):");
        System.out.println("   Inventário A: " + inventarioA);
        System.out.println("   Inventário B: " + inventarioB);
        
        Map<Integer, String> inventarioMesclado = mesclarMapas(inventarioA, inventarioB);
        
        System.out.println("\n   Inventário Mesclado (B prevalece em conflitos): " + inventarioMesclado);
        
    }
}
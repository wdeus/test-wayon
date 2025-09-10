package br.com.wayon;

import java.util.ArrayList;
import java.util.List;

public class Anagrama {

    /**
     * Gera todos os anagramas a partir de uma lista de strings (letras distintas).
     * @param letras Lista de strings, cada uma representando uma letra.
     * @return Lista de anagramas possíveis (como strings).
     */
    public static List<String> gerarAnagramas(List<String> letras) {
        List<String> anagramas = new ArrayList<>();

        if (letras == null || letras.isEmpty()) {
            return anagramas;
        }
        for (String letra : letras) {
            if (letra == null || letra.length() != 1 || !letra.matches("[a-zA-Z]")) {
                throw new IllegalArgumentException("Valor inválido na lista.");
            }
        }

        gerar("", letras, anagramas);
        return anagramas;
    }

    /**
     * Função recursiva que constrói os anagramas.
     * @param construcaoAtual Parte já formada do anagrama.
     * @param letrasDisponiveis Letras que ainda não foram usadas.
     * @param anagramas Lista acumuladora dos anagramas.
     */
    private static void gerar(String construcaoAtual, List<String> letrasDisponiveis, List<String> anagramas) {
        if (letrasDisponiveis.isEmpty()) {
            anagramas.add(construcaoAtual);
        } else {
            for (int i = 0; i < letrasDisponiveis.size(); i++) {
                String letraEscolhida = letrasDisponiveis.get(i);
                List<String> novasLetrasDisponiveis = new ArrayList<>(letrasDisponiveis);
                novasLetrasDisponiveis.remove(i);
                gerar(construcaoAtual + letraEscolhida, novasLetrasDisponiveis, anagramas);
            }
        }
    }
}

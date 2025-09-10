package br.com.wayon;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class AnagramaTest {

    private static Stream<TesteEntradaEsperado> fornecerCasosDeAnagramas() {
        return Stream.of(
                new TesteEntradaEsperado(
                        List.of("a", "b", "c"),
                        List.of("abc", "acb", "bac", "bca", "cab", "cba")
                ),
                new TesteEntradaEsperado(
                        List.of("x", "y"),
                        List.of("xy", "yx")
                ),
                new TesteEntradaEsperado(
                        List.of("z"),
                        List.of("z")
                )
        );
    }

    @ParameterizedTest
    @MethodSource("fornecerCasosDeAnagramas")
    void deveGerarAnagramasCorretamente(TesteEntradaEsperado caso) {
        List<String> resultado = Anagrama.gerarAnagramas(caso.entrada());

        assertEquals(caso.esperados().size(), resultado.size());
        assertTrue(resultado.containsAll(caso.esperados()));
    }

    @Test
    void deveGerarAnagramaQuandoEntradaPossuiUmaLetra() {
        List<String> resultado = Anagrama.gerarAnagramas(List.of("a"));
        assertEquals(1, resultado.size());
        assertEquals("a", resultado.get(0));
    }

    @Test
    void deveRetornarListaVaziaQuandoEntradaForVazia() {
        List<String> resultado = Anagrama.gerarAnagramas(List.of());
        assertTrue(resultado.isEmpty());
    }

    @Test
    void deveLancarExcecaoQuandoEntradaContemValorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            Anagrama.gerarAnagramas(List.of("a", "1"));
        });
    }

    // 🔹 Classe auxiliar para estruturar os dados do teste parametrizado
    private record TesteEntradaEsperado(List<String> entrada, List<String> esperados) {}

}
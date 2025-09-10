# Gerador de Anagramas (Java)

Este repositório contém uma implementação em **Java** para gerar **todos os anagramas** possíveis a partir de um conjunto de **letras distintas**. A solução prioriza **clareza**, inclui **validações básicas** e utiliza **recursão**.

---

## ✨ Objetivo

Dado um grupo de letras distintas (por exemplo, `["a", "b", "c"]`), produzir todas as disposições possíveis:

```
abc, acb, bac, bca, cab, cba
```

---

## 🧩 API principal

O método principal recebe uma **lista de strings**, onde cada item representa uma letra única, e retorna uma lista com todos os anagramas possíveis.

### Validações implementadas

* **Lista nula ou vazia** → retorna lista vazia.
* **Cada item da lista** deve ser:

    * não nulo,
    * de **comprimento 1**,
    * uma letra ASCII (`[a-zA-Z]`).

> Qualquer violação lança `IllegalArgumentException`.

---

## 🧠 Lógica do algoritmo

A geração de anagramas é um problema de **permutação**. A solução usa **recursão**:

1. **Estrutura de dados**:

    * `construcaoAtual`: parte do anagrama já formada.
    * `letrasDisponiveis`: letras ainda não utilizadas.

2. **Caso base**:

    * Quando `letrasDisponiveis` está vazia, `construcaoAtual` contém um anagrama completo e é adicionado à lista de resultados.

3. **Passo recursivo**:

    * Itera por cada letra disponível.
    * **Fixa** a letra atual.
    * Remove a letra do conjunto disponível.
    * Chama recursivamente com a letra adicionada ao `construcaoAtual`.

### Exemplo — entrada `["a","b","c"]`

* Primeiro nível: escolhe `"a"` → chama `("a", ["b","c"])`

    * Segundo nível: escolhe `"b"` → chama `("ab", ["c"])`

        * Terceiro nível: escolhe `"c"` → `("abc", [])` → adiciona `"abc"`
    * Segundo nível: escolhe `"c"` → gera `"acb"`
* Primeiro nível: escolhe `"b"` → gera `"bac"` e `"bca"`
* Primeiro nível: escolhe `"c"` → gera `"cab"` e `"cba"`

Resultado final: `["abc","acb","bac","bca","cab","cba"]`.

## ▶️ Como executar

Exemplo de uso:

1. Crie a lista de letras: `List.of("a", "b", "c")`
2. Chame o método principal.
3. Imprima ou manipule a lista de anagramas retornada.

## 🧪 Testes sugeridos

* Use **JUnit 5**.

* Inclua:

    * Testes **parametrizados** cobrindo várias entradas, por exemplo:

        * `["a","b","c"]`
        * `["x","y"]`
        * `["z"]`
    * Casos de borda:

        * lista vazia → retorna lista vazia.
        * entrada inválida (`["1"]`, `["a", null]`, etc.) → deve lançar exceção.

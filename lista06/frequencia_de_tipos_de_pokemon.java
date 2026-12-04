import java.io.IOException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {

    static class Pokemon {
        private String nome;
        private String tipo;

        public Pokemon(String nome, String tipo) {
            this.nome = nome;
            this.tipo = tipo;
        }

        public String getNome() {
            return this.nome;
        }

        public String getTipo() {
            return this.tipo;
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int n = entrada.nextInt();

            Map<String, Integer> contagemTipos = new TreeMap<>();

            for (int i = 0; i < n; i++) {
                String nome = entrada.next();
                String tipo = entrada.next();

                Pokemon pokemon = new Pokemon(nome, tipo);

                String tipoAtual = pokemon.getTipo();
                contagemTipos.put(tipoAtual, contagemTipos.getOrDefault(tipoAtual, 0) + 1);
            }

            for (Map.Entry<String, Integer> entry : contagemTipos.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }

        entrada.close();
    }

}

/*
Frequência de Tipos de Pokémon

Problema
O Professor Carvalho precisa de sua ajuda para catalogar os tipos de Pokémon encontrados em uma determinada rota. Ele te deu uma lista de todos os Pokémon que capturou, cada um com seu nome e tipo principal. Sua tarefa é criar um programa que conte quantos Pokémon de cada tipo existem na lista e, ao final, imprima a contagem de cada tipo em ordem alfabética.



Entrada
A entrada começa com um inteiro N (1 ≤ N ≤ 100), o número de Pokémon capturados. As N linhas seguintes contêm, cada uma, o nome do Pokémon (uma única palavra) e seu tipo principal (uma única palavra), separados por um espaço.



Saída
A saída deve listar cada tipo de Pokémon encontrado, seguido pelo número de ocorrências, no formato "[Tipo]: [Quantidade]". A lista de tipos deve ser impressa em ordem alfabética.

*/

/*

-----------------
Samples Input
-----------------
6
Pikachu Eletrico
Charmander Fogo
Squirtle Agua
Bulbasaur Grama
Vaporeon Agua
Weedle Venenoso


-----------------
Samples Output
-----------------
Agua: 2
Eletrico: 1
Fogo: 1
Grama: 1
Venenoso: 1


 */
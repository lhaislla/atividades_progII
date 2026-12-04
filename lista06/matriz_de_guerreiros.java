import java.io.IOException;
import java.util.Scanner;

public class matriz_de_guerreiros {

    static class Guerreiro {
        private String nome;
        private int poder;

        public Guerreiro(String nome, int poder) {
            this.nome = nome;
            this.poder = poder;
        }

        public String getNome() {
            return this.nome;
        }

        public int getPoder() {
            return this.poder;
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int l = entrada.nextInt();
            int c = entrada.nextInt();

            Guerreiro[][] campo = new Guerreiro[l][c];

            int maiorPoder = -1;
            int linhaMaior = 0;
            int colunaMaior = 0;

            for (int i = 0; i < l; i++) {
                for (int j = 0; j < c; j++) {
                    String nome = entrada.next();
                    int poder = entrada.nextInt();

                    campo[i][j] = new Guerreiro(nome, poder);

                    if (poder > maiorPoder) {
                        maiorPoder = poder;
                        linhaMaior = i;
                        colunaMaior = j;
                    }
                }
            }

            Guerreiro campeao = campo[linhaMaior][colunaMaior];
            System.out.println("Guerreiro mais poderoso: " + campeao.getNome() + " (L:" + linhaMaior + ", C:" + colunaMaior + ") com poder de " + campeao.getPoder());
        }

        entrada.close();
    }

}


/*
Matriz de Guerreiros

Problema
Em um reino de fantasia, um grande exército está sendo formado em um campo de batalha, organizado em uma formação retangular. Cada posição no campo é ocupada por um guerreiro, que possui um nome e um poder de ataque. Sua tarefa, como general, é criar um programa que represente este campo de batalha como uma matriz de objetos Guerreiro. Após montar a formação, você deve encontrar o guerreiro com o maior poder de ataque e relatar sua posição (linha e coluna) e seus dados.



Entrada
A entrada começa com dois inteiros L e C (1 ≤ L, C ≤ 10), representando o número de linhas e colunas do campo de batalha. As L * C linhas seguintes contêm os dados de cada guerreiro para preencher a matriz, linha por linha. Cada linha contém o nome do guerreiro (uma única palavra) e seu poder de ataque (um inteiro).



Saída
A saída deve ser uma única linha no formato: "Guerreiro mais poderoso: [Nome] (L:[linha], C:[coluna]) com poder de [Poder]", onde [linha] e [coluna] são os índices da matriz (começando em 0). Se houver empate no poder, considere o primeiro que foi lido.

*/


/*
-----------------
Samples Input
-----------------
2 2
Arthur 100
Lancelot 120
Goliath 150
Percival 110


-----------------
Samples Output
-----------------
Guerreiro mais poderoso: Goliath (L:1, C:0) com poder de 150
*/
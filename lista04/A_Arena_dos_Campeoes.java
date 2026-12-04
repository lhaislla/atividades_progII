import java.io.IOException;
import java.util.Scanner;

public class A_Arena_dos_Campeoes {

    static abstract class Personagem {
        protected String nome;
        protected int hp;

        public Personagem(String nome, int hp) {
            this.nome = nome;
            this.hp = hp;
        }

        public abstract void exibirStatus();
    }

    static class Guerreiro extends Personagem {
        private int furia;

        public Guerreiro(String nome, int hp, int furia) {
            super(nome, hp);
            this.furia = furia;
        }

        @Override
        public void exibirStatus() {
            System.out.println("Guerreiro " + this.nome + " - HP: " + this.hp + ", Furia: " + this.furia);
        }
    }

    static class Mago extends Personagem {
        private int mana;

        public Mago(String nome, int hp, int mana) {
            super(nome, hp);
            this.mana = mana;
        }

        @Override
        public void exibirStatus() {
            System.out.println("Mago " + this.nome + " - HP: " + this.hp + ", Mana: " + this.mana);
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNext()) {
            String tipo = entrada.next();
            String nome = entrada.next();
            int hp = entrada.nextInt();
            int atributoEspecial = entrada.nextInt();

            Personagem personagem = null;

            if (tipo.equalsIgnoreCase("Guerreiro")) {
                personagem = new Guerreiro(nome, hp, atributoEspecial);
            } else if (tipo.equalsIgnoreCase("Mago")) {
                personagem = new Mago(nome, hp, atributoEspecial);
            }

            if (personagem != null) {
                personagem.exibirStatus();
            }
        }

        entrada.close();
    }

}













/*
A Arena dos Campeões

No grande torneio de "Codemmorath", heróis de todas as classes se enfrentam. As duas classes mais populares são os Guerreiros, que contam com sua Fúria para esmagar os inimigos, e os Magos, que utilizam sua vasta Mana para conjurar feitiços devastadores. Ambos são Personagens e compartilham atributos como nome e pontos de vida (HP), mas seus recursos de combate são únicos.

Sua tarefa é criar um sistema que leia os dados de um personagem e o categorize corretamente, exibindo suas informações de forma padronizada. Você precisará criar uma classe base Personagem e duas classes filhas, Guerreiro e Mago.


Entrada
A entrada consiste em uma única linha contendo quatro valores separados por espaço:

Um String representando o tipo do personagem (Guerreiro ou Mago).
Um String sem espaços para o nome do personagem.
Um int para os pontos de vida (HP).
Um int para o atributo especial (Fúria para o Guerreiro, Mana para o Mago).


Saída
A saída deve ser uma única linha formatada da seguinte maneira:

Para Guerreiro: Guerreiro Kael - HP: 150, Furia: 85
Para Mago: Mago Elara - HP: 100, Mana: 120

*/

/*
-----------------
Samples Input
-----------------
Guerreiro Kael 150 85


-----------------
Samples Output
-----------------
Guerreiro Kael - HP: 150, Furia: 85
*/
import java.io.IOException;
import java.util.Scanner;

public class Main {

    static abstract class RoboMusico {
        protected String nome;

        public RoboMusico(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return this.nome;
        }

        public abstract String tocar();
    }

    static class RoboBaterista extends RoboMusico {
        public RoboBaterista(String nome) {
            super(nome);
        }

        @Override
        public String tocar() {
            return this.nome + ": Batida forte e ritmada que estremece o chao!";
        }
    }

    static class RoboGuitarrista extends RoboMusico {
        public RoboGuitarrista(String nome) {
            super(nome);
        }

        @Override
        public String tocar() {
            return this.nome + ": Solo de guitarra virtuoso e cheio de energia!";
        }
    }

    static class RoboTecladista extends RoboMusico {
        public RoboTecladista(String nome) {
            super(nome);
        }

        @Override
        public String tocar() {
            return this.nome + ": Melodia de teclado harmoniosa e envolvente.";
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int n = entrada.nextInt();
            RoboMusico[] orquestra = new RoboMusico[n];

            for (int i = 0; i < n; i++) {
                String tipo = entrada.next().toLowerCase();
                String nome = entrada.next();

                if (tipo.equals("baterista")) {
                    orquestra[i] = new RoboBaterista(nome);
                } else if (tipo.equals("guitarrista")) {
                    orquestra[i] = new RoboGuitarrista(nome);
                } else if (tipo.equals("tecladista")) {
                    orquestra[i] = new RoboTecladista(nome);
                }
            }

            for (int i = 0; i < n; i++) {
                if (orquestra[i] != null) {
                    System.out.println(orquestra[i].tocar());
                }
            }
        }

        entrada.close();
    }

}

/*
A Orquestra Mecânica

Problema
O famoso inventor, Dr. Cogsworth, criou uma orquestra composta inteiramente por robôs. Cada RoboMusico é especializado em um instrumento: temos o RoboBaterista, o RoboGuitarrista e o RoboTecladista. Todos eles sabem como "tocar", mas a melodia que produzem é completamente diferente. O Dr. Cogsworth precisa de um programa para reger a orquestra, mandando cada robô tocar sua parte.



Seu trabalho é modelar este sistema. Crie uma classe abstrata RoboMusico com um método abstrato tocar(). Em seguida, crie as três classes concretas que herdam de RoboMusico e implementam o método tocar() para retornar a String que representa o som de seu instrumento. O programa principal irá ler uma lista de robôs, armazená-los e, em seguida, fazer com que todos toquem em sequência.



Entrada
A primeira linha contém um inteiro N, o número de robôs na orquestra. As próximas N linhas contêm os dados de cada robô:

Um String para o tipo do robô (Baterista, Guitarrista, Tecladista).
Um String para o nome (modelo) do robô.


Saída
Para cada robô, na ordem de entrada, imprima o som que ele produz, em uma nova linha. O formato deve ser:

Baterista: [Nome]: Batida forte e ritmada que estremece o chao!
Guitarrista: [Nome]: Solo de guitarra virtuoso e cheio de energia!
Tecladista: [Nome]: Melodia de teclado harmoniosa e envolvente.
*/
/*
-----------------
Samples Input
-----------------

3 Guitarrista SlashBot Baterista Animaltron Tecladista Keysy

-----------------
Samples Output
-----------------
SlashBot: Solo de guitarra virtuoso e cheio de energia!
Animaltron: Batida forte e ritmada que estremece o chao!
Keysy: Melodia de teclado harmoniosa e envolvente.
*/

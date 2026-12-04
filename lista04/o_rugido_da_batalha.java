import java.io.IOException;
import java.util.Scanner;

public class o_rugido_da_batalha {

    static abstract class Monstro {
        protected String nome;
        protected int forca;

        public Monstro(String nome, int forca) {
            this.nome = nome;
            this.forca = forca;
        }

        public String getNome() {
            return this.nome;
        }

        public int getForca() {
            return this.forca;
        }

        public abstract String atacar();
    }

    static class Orc extends Monstro {
        public Orc(String nome, int forca) {
            super(nome, forca);
        }

        @Override
        public String atacar() {
            return this.nome + " brande seu machado com forca de " + this.forca + "!";
        }
    }

    static class VermeDaAreia extends Monstro {
        public VermeDaAreia(String nome, int forca) {
            super(nome, forca);
        }

        @Override
        public String atacar() {
            return this.nome + " emerge da areia com um bote de forca " + this.forca + "!";
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int n = entrada.nextInt();

            for (int i = 0; i < n; i++) {
                String tipo = entrada.next().toLowerCase();
                String nome = entrada.next();
                int forca = entrada.nextInt();

                Monstro monstro = null;

                if (tipo.equals("orc")) {
                    monstro = new Orc(nome, forca);
                } else if (tipo.equals("vermedaareia")) {
                    monstro = new VermeDaAreia(nome, forca);
                }

                if (monstro != null) {
                    System.out.println(monstro.atacar());
                }
            }
        }

        entrada.close();
    }

}


/*
O Rugido da Batalha

Problema
Em uma masmorra escura, diferentes monstros aguardam aventureiros desavisados. Cada monstro ataca de uma maneira única. Um Orc brande seu machado com força bruta, enquanto um Verme da Areia emerge do chão para emboscar sua presa. Embora todos os monstros possuam um método de ataque, a forma como ele é executado e a mensagem exibida são específicas para cada tipo de criatura.



Seu desafio é criar um sistema que simule os ataques de vários monstros. Você deve criar uma classe base Monstro com um método atacar(). Em seguida, crie classes filhas como Orc e VermeDaAreia que herdam de Monstro e sobrescrevem o método atacar() para retornar uma String de ataque personalizada.



Entrada
A primeira linha da entrada contém um inteiro N, o número de monstros na masmorra. As N linhas seguintes contêm, cada uma, os dados de um monstro:

Um String para o tipo do monstro (Orc ou VermeDaAreia).
Um String para o nome do monstro.
Um int para a força do monstro.


Saída
Para cada monstro, na ordem em que foram lidos, imprima o resultado de seu ataque em uma nova linha. O formato deve ser:

Para Orc: [Nome] brande seu machado com forca de [Forca]!
Para VermeDaAreia: [Nome] emerge da areia com um bote de forca [Forca]!

*/

/*
-----------------
Samples Input
-----------------
3 Orc Grishnak 50 VermeDaAreia Thumper 80 Orc Ugluk 45


-----------------
Samples Output
-----------------
Grishnak brande seu machado com forca de 50!
Thumper emerge da areia com um bote de forca 80!
Ugluk brande seu machado com forca de 45!
*/

/*
Assunto: Polimorfismo e Sobrescrita de Métodos
*/
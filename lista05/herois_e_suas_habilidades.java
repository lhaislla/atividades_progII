import java.io.IOException;
import java.util.Scanner;

public class Main {

    interface IVoavel {
        void voar();
    }

    static abstract class Heroi {
        protected String nome;
        protected int forca;

        public Heroi(String nome, int forca) {
            this.nome = nome;
            this.forca = forca;
        }

        public String getNome() {
            return this.nome;
        }

        public abstract void ataqueBasico();
    }

    static class Guerreiro extends Heroi {
        public Guerreiro(String nome, int forca) {
            super(nome, forca);
        }

        @Override
        public void ataqueBasico() {
            System.out.println("Guerreiro " + this.nome + " ataca com sua espada!");
        }
    }

    static class Arcanjo extends Heroi implements IVoavel {
        public Arcanjo(String nome, int forca) {
            super(nome, forca);
        }

        @Override
        public void ataqueBasico() {
            System.out.println("Arcanjo " + this.nome + " lanca uma luz divina!");
        }

        @Override
        public void voar() {
            System.out.println("Arcanjo " + this.nome + " voa graciosamente pelos ceus!");
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNext()) {
            String tipo = entrada.next().toLowerCase();
            String nome = entrada.next();
            int forca = entrada.nextInt();
            String comando = entrada.next().toUpperCase();

            Heroi heroi = null;

            if (tipo.equals("guerreiro")) {
                heroi = new Guerreiro(nome, forca);
            } else if (tipo.equals("arcanjo")) {
                heroi = new Arcanjo(nome, forca);
            }

            if (heroi != null) {
                if (comando.equals("ATACAR")) {
                    heroi.ataqueBasico();
                } else if (comando.equals("VOAR")) {
                    if (heroi instanceof IVoavel) {
                        ((IVoavel) heroi).voar();
                    } else {
                        System.out.println(heroi.getNome() + " nao pode executar esta acao.");
                    }
                }
            }
        }

        entrada.close();
    }

}


/*
Heróis e suas Habilidades

Problema
Em um mundo de fantasia, heróis de diferentes classes lutam contra o mal. Todos os heróis têm nome, forca e um ataqueBasico(). No entanto, alguns heróis possuem habilidades especiais, como a capacidade de voar.



Sua missão é modelar este sistema. Crie uma classe abstrata Heroi com atributos nome, forca e um método abstrato ataqueBasico(). Crie também uma interface IVoavel com um método voar().



Implemente duas classes que herdam de Heroi:



Guerreiro: Seu ataqueBasico imprime "Guerreiro [nome] ataca com sua espada!".
Arcanjo: Também é um Heroi e, além disso, implementa IVoavel. Seu ataqueBasico imprime "Arcanjo [nome] lanca uma luz divina!". O método voar() deve imprimir "Arcanjo [nome] voa graciosamente pelos ceus!".


O programa receberá o tipo de herói, seu nome e sua força. Em seguida, receberá um comando: "ATACAR" ou "VOAR". Você deve executar a ação correspondente. Se um herói que não pode voar receber o comando "VOAR", você deve imprimir uma mensagem específica.


Entrada
A entrada possui duas linhas.

A primeira linha contém o tipo do herói (string: "guerreiro" ou "arcanjo"), seguido de seu nome (string sem espaços) e sua força (inteiro).
A segunda linha contém o comando a ser executado (string: "ATACAR" ou "VOAR").


Saída
A saída é a string resultante da execução do comando no herói especificado. Se a ação for impossível, a saída deve ser "[nome do heroi] nao pode executar esta acao."


*/

/*
-----------------
Samples Input
-----------------
arcanjo Azrael 100
VOAR
-----------------
Samples Output
-----------------
Arcanjo Azrael voa graciosamente pelos ceus!

*/
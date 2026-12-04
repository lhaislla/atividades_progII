import java.io.IOException;
import java.util.Scanner;

public class Main {

    static abstract class Instrumento {
        protected String nome;

        public Instrumento(String nome) {
            this.nome = nome;
        }

        public void afinar() {
            System.out.println("Afinando o " + this.nome);
        }

        public abstract void tocar();
    }

    static class Violao extends Instrumento {
        public Violao() {
            super("Violao");
        }

        @Override
        public void tocar() {
            System.out.println("Dedilhar das cordas... Soommm!");
        }
    }

    static class Piano extends Instrumento {
        public Piano() {
            super("Piano");
        }

        @Override
        public void tocar() {
            System.out.println("Melodia suave das teclas... Plim!");
        }
    }

    static class Bateria extends Instrumento {
        public Bateria() {
            super("Bateria");
        }

        @Override
        public void tocar() {
            System.out.println("Batida forte e ritmada... Tum tum ta!");
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNext()) {
            String tipo = entrada.next().toLowerCase();

            Instrumento instrumento = null;

            if (tipo.equals("violao")) {
                instrumento = new Violao();
            } else if (tipo.equals("piano")) {
                instrumento = new Piano();
            } else if (tipo.equals("bateria")) {
                instrumento = new Bateria();
            }

            if (instrumento != null) {
                instrumento.afinar();
                instrumento.tocar();
            }
        }

        entrada.close();
    }

}




/*
Problema
Você foi contratado como o maestro digital de uma orquestra muito peculiar! Cada músico toca seu instrumento de uma forma única. Para organizar a apresentação, você precisa criar um sistema que modele os instrumentos. Todos os instrumentos têm um nome e uma forma de serem afinados, mas o som que produzem (tocar()) é completamente diferente.

Sua tarefa é criar uma classe abstrata Instrumento que contenha um atributo nome e um método concreto afinar(), que sempre imprime "Afinando o [nome do instrumento]". Ela também deve ter um método abstrato tocar(). Em seguida, crie três classes concretas: Violao, Piano e Bateria, que herdam de Instrumento. Cada uma deve implementar o método tocar() para imprimir um som característico.

O programa receberá o nome de um instrumento e deverá simular o processo de afinação e toque daquele instrumento.


Entrada
A entrada consiste em uma única linha contendo uma string que representa o tipo do instrumento a ser tocado. As opções são: "violao", "piano" ou "bateria".


Saída
A saída deve conter duas linhas. A primeira linha mostra a mensagem de afinação e a segunda linha mostra o som característico do instrumento.

*/






/*
-----------------
Samples Input
-----------------
violao
-----------------
Samples Output
-----------------
Afinando o Violao
Dedilhar das cordas... Soommm!

*/
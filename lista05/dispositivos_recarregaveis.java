import java.io.IOException;
import java.util.Scanner;

public class Main {

    interface IRecarregavel {
        int verificarNivelBateria();
        void recarregar(int horas);
    }

    static abstract class Dispositivo implements IRecarregavel {
        protected int bateria;

        public Dispositivo(int bateriaInicial) {
            this.bateria = bateriaInicial;
        }

        @Override
        public int verificarNivelBateria() {
            return this.bateria;
        }

        protected void aumentarBateria(int ganhoPorHora, int horas) {
            this.bateria += ganhoPorHora * horas;
            if (this.bateria > 100) {
                this.bateria = 100;
            }
        }
    }

    static class Celular extends Dispositivo {
        public Celular() {
            super(20);
        }

        @Override
        public void recarregar(int horas) {
            aumentarBateria(15, horas);
        }
    }

    static class CarroEletrico extends Dispositivo {
        public CarroEletrico() {
            super(10);
        }

        @Override
        public void recarregar(int horas) {
            aumentarBateria(25, horas);
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNext()) {
            String tipo = entrada.next().toLowerCase();
            int horas = entrada.nextInt();

            IRecarregavel dispositivo = null;

            if (tipo.equals("celular")) {
                dispositivo = new Celular();
            } else if (tipo.equals("carro")) {
                dispositivo = new CarroEletrico();
            }

            if (dispositivo != null) {
                dispositivo.recarregar(horas);
                System.out.println("Nivel final da bateria: " + dispositivo.verificarNivelBateria() + "%");
            }
        }

        entrada.close();
    }

}


/*
Dispositivos Recarregáveis


Problema
No mundo moderno, temos uma infinidade de dispositivos eletrônicos. Um Celular e um CarroEletrico são coisas completamente diferentes, mas ambos compartilham uma capacidade crucial: eles podem ser recarregados. Sua tarefa é modelar essa capacidade comum usando uma interface.



Crie uma interface chamada IRecarregavel com um método verificarNivelBateria() que retorna um int e um método recarregar(int horas) que não retorna nada.



Depois, crie duas classes: Celular e CarroEletrico. Ambas devem implementar a interface IRecarregavel.



Celular: Começa com 20% de bateria. Cada hora de recarga aumenta a bateria em 15%. O nível não pode passar de 100.

CarroEletrico: Começa com 10% de bateria. Cada hora de recarga aumenta a bateria em 25%. O nível também não pode passar de 100.

Seu programa receberá o tipo do dispositivo e o número de horas para recarregar. Ele deve instanciar o objeto correto, recarregá-lo e, em seguida, imprimir o nível final da bateria.



Entrada
A entrada consiste em uma única linha com duas informações separadas por espaço: uma string indicando o tipo do dispositivo ("celular" ou "carro") e um número inteiro H (0 <= H <= 10) representando as horas de recarga.



Saída
A saída deve ser uma única linha no formato: "Nivel final da bateria: X%".


*/




/*
-----------------
Samples Input
-----------------
celular 2
-----------------
Samples Output
-----------------
Nivel final da bateria: 50%

*/
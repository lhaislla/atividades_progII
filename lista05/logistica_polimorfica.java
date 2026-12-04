import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    interface IMetodoEntrega {
        double calcularCusto(double distancia);
    }

    static class Drone implements IMetodoEntrega {
        @Override
        public double calcularCusto(double distancia) {
            return distancia * 0.75;
        }
    }

    static class Motoboy implements IMetodoEntrega {
        @Override
        public double calcularCusto(double distancia) {
            return 5.00 + (distancia * 0.50);
        }
    }

    static class Bicicleta implements IMetodoEntrega {
        @Override
        public double calcularCusto(double distancia) {
            return distancia * 1.20;
        }
    }

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);
        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int n = entrada.nextInt();
            double custoTotal = 0.0;

            for (int i = 0; i < n; i++) {
                String tipo = entrada.next().toLowerCase();
                double distancia = entrada.nextDouble();

                IMetodoEntrega entrega = null;

                if (tipo.equals("drone")) {
                    entrega = new Drone();
                } else if (tipo.equals("moto")) {
                    entrega = new Motoboy();
                } else if (tipo.equals("bike")) {
                    entrega = new Bicicleta();
                }

                if (entrega != null) {
                    custoTotal += entrega.calcularCusto(distancia);
                }
            }

            System.out.printf("Custo total: R$ %.2f\n", custoTotal);
        }

        entrada.close();
    }

}


/*
Logística Polimórfica

Problema
A startup "LogiRápido" precisa de um sistema para calcular os custos de suas entregas, que são feitas por diferentes tipos de veículos. Cada veículo tem uma fórmula de custo diferente. Em vez de usar um if/else gigante, você, como dev sênior, decidiu usar o poder do polimorfismo!

Crie uma interface IMetodoEntrega com um único método double calcularCusto(double distancia). Crie três classes que implementam essa interface: Drone, Motoboy, e Bicicleta.

Drone: O custo é distancia * 0.75.
Motoboy: O custo é 5.00 (taxa fixa) + distancia * 0.50.
Bicicleta: O custo é distancia * 1.20.
Seu programa receberá uma lista de entregas, cada uma com um tipo de veículo e uma distância. Você deve calcular o custo total de todas as entregas e imprimi-lo.



Entrada
A primeira linha da entrada contém um inteiro N (1 <= N <= 50), o número de entregas. As próximas N linhas contêm, cada uma, uma string para o tipo de veículo ("drone", "moto", "bike") e um número de ponto flutuante D (0.0 <= D <= 1000.0) para a distância.



Saída
 A saída deve ser uma única linha no formato "Custo total: R$ XX.XX", com o valor total formatado com duas casas decimais.

*/



/*
-----------------
Samples Input
-----------------
3
moto 10.0
drone 5.5
bike 2.0
-----------------
Samples Output
-----------------
Custo total: R$ 16.53

*/
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class fechamento_caixa_food_truck {

    static class Venda {
        private String lanche;
        private double preco;

        public Venda(String lanche, double preco) {
            this.lanche = lanche;
            this.preco = preco;
        }

        public String getLanche() {
            return this.lanche;
        }

        public double getPreco() {
            return this.preco;
        }
    }

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);
        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int n = entrada.nextInt();
            Venda[] vendas = new Venda[n];
            double totalVendas = 0.0;

            for (int i = 0; i < n; i++) {
                String lanche = entrada.next();
                double preco = entrada.nextDouble();
                
                vendas[i] = new Venda(lanche, preco);
                totalVendas += vendas[i].getPreco();
            }

            System.out.printf("Total de vendas: R$ %.2f\n", totalVendas);
        }

        entrada.close();
    }

}



/*
O Fechamento do Caixa do Food Truck


Problema
O "JavaLicious", seu food truck de lanches gourmet, teve um dia movimentado! Agora, ao final do expediente, você precisa fazer o fechamento do caixa. Você anotou cada venda em um sistema simplificado, registrando o nome do lanche e o preço. Sua tarefa é criar um programa que leia os dados de todas as vendas do dia, armazene-os em um array de objetos Venda e, ao final, calcule e imprima o valor total vendido.



Entrada
A entrada começa com um inteiro N (1 ≤ N ≤ 100), representando o número de vendas realizadas. As N linhas seguintes contêm, cada uma, o nome de um lanche (uma única palavra sem espaços) e o seu preço (um número de ponto flutuante), separados por um espaço.



Saída
A saída deve ser uma única linha no formato "Total de vendas: R$ X.XX", onde X.XX é o valor total das vendas, formatado com duas casas decimais.


*/



/*
-----------------
Samples Input
-----------------
3
X-Burger 25.00
HotDog 18.50
Suco 24.00

-----------------
Samples Output
-----------------

Total de vendas: R$ 67.50

*/
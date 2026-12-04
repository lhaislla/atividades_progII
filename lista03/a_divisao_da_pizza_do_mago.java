import java.util.Scanner;

public class a_divisao_da_pizza_do_mago {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int fatias = scanner.nextInt();
        int aprendizes = scanner.nextInt();

        DivisorPizza divisor = new DivisorPizza(fatias, aprendizes);

        System.out.println(divisor.getFatiasPorAprendiz() + " " + divisor.getSobrasMerlin());

        scanner.close();
    }
}

class DivisorPizza {
    private int totalFatias;
    private int quantidadeAprendizes;

    public DivisorPizza(int totalFatias, int quantidadeAprendizes) {
        this.totalFatias = totalFatias;
        this.quantidadeAprendizes = quantidadeAprendizes;
    }

    public int getFatiasPorAprendiz() {
        return this.totalFatias / this.quantidadeAprendizes;
    }

    public int getSobrasMerlin() {
        return this.totalFatias % this.quantidadeAprendizes;
    }

    public int getTotalFatias() {
        return this.totalFatias;
    }

    public void setTotalFatias(int totalFatias) {
        this.totalFatias = totalFatias;
    }

    public int getQuantidadeAprendizes() {
        return this.quantidadeAprendizes;
    }

    public void setQuantidadeAprendizes(int quantidadeAprendizes) {
        this.quantidadeAprendizes = quantidadeAprendizes;
    }
}







/*
-----------------
Samples Input
-----------------
25 4
-----------------
Samples Output
-----------------
6 1


*/
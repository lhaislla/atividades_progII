import java.util.Locale;
import java.util.Scanner;

public class o_medidor_de_cafeina_do_programador {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int cafe = scanner.nextInt();
        int cha = scanner.nextInt();
        int refri = scanner.nextInt();

        MedidorCafeina medidor = new MedidorCafeina(cafe, cha, refri);

        System.out.printf("Total de cafeina: %.1f%n", medidor.calcularTotalCafeina());

        scanner.close();
    }
}

class MedidorCafeina {
    private int qtdCafe;
    private int qtdCha;
    private int qtdRefri;

    public MedidorCafeina(int qtdCafe, int qtdCha, int qtdRefri) {
        this.qtdCafe = qtdCafe;
        this.qtdCha = qtdCha;
        this.qtdRefri = qtdRefri;
    }

    public double calcularTotalCafeina() {
        return (this.qtdCafe * 95.5) + (this.qtdCha * 47.2) + (this.qtdRefri * 34.8);
    }

    public int getQtdCafe() {
        return this.qtdCafe;
    }

    public void setQtdCafe(int qtdCafe) {
        this.qtdCafe = qtdCafe;
    }

    public int getQtdCha() {
        return this.qtdCha;
    }

    public void setQtdCha(int qtdCha) {
        this.qtdCha = qtdCha;
    }

    public int getQtdRefri() {
        return this.qtdRefri;
    }

    public void setQtdRefri(int qtdRefri) {
        this.qtdRefri = qtdRefri;
    }
}



/*
-----------------
Samples Input
-----------------
5 2 3
-----------------
Samples Output
-----------------
Total de cafeina: 676.3

*/
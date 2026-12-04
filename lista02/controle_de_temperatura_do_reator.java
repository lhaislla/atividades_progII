import java.util.Scanner;

public class controle_de_temperatura_do_reator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }

        int tempInicial = Integer.parseInt(scanner.nextLine().trim());
        Reator reator = new Reator(tempInicial);

        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }

        int n = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < n; i++) {
            if (scanner.hasNextLine()) {
                int novaTemp = Integer.parseInt(scanner.nextLine().trim());
                reator.setTemperatura(novaTemp);
            }
        }

        System.out.println("Temperatura final: " + reator.getTemperaturaAtual() + "C");
        System.out.println("Variação total: " + reator.getVariacaoTotal() + "C");

        scanner.close();
    }
}

class Reator {
    private int temperaturaAtual;
    private int variacaoTotal;

    public Reator(int temperaturaAtual) {
        this.temperaturaAtual = temperaturaAtual;
        this.variacaoTotal = 0;
    }

    public void setTemperatura(int novaTemperatura) {
        if (novaTemperatura >= 200 && novaTemperatura <= 500) {
            this.variacaoTotal += Math.abs(novaTemperatura - this.temperaturaAtual);
            this.temperaturaAtual = novaTemperatura;
        }
    }

    public int getTemperaturaAtual() {
        return this.temperaturaAtual;
    }

    public int getVariacaoTotal() {
        return this.variacaoTotal;
    }
}









/*
-----------------
Samples Input
-----------------
300
4
350
150
480
600

-----------------
Samples Output
-----------------
Temperatura final: 480C
Variação total: 180C


*/
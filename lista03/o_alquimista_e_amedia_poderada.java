import java.util.Locale;
import java.util.Scanner;

public class o_alquimista_e_amedia_poderada {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextDouble()) {
            scanner.close();
            return;
        }

        double m1 = scanner.nextDouble();
        double p1 = scanner.nextDouble();
        
        double m2 = scanner.nextDouble();
        double p2 = scanner.nextDouble();
        
        double m3 = scanner.nextDouble();
        double p3 = scanner.nextDouble();

        Ingrediente ing1 = new Ingrediente(m1, p1);
        Ingrediente ing2 = new Ingrediente(m2, p2);
        Ingrediente ing3 = new Ingrediente(m3, p3);

        MisturaAlquimica mistura = new MisturaAlquimica(ing1, ing2, ing3);

        System.out.printf("%.6f%n", mistura.calcularPurezaFinal());

        scanner.close();
    }
}

class Ingrediente {
    private double massa;
    private double pureza;

    public Ingrediente(double massa, double pureza) {
        this.massa = massa;
        this.pureza = pureza;
    }

    public double getMassa() {
        return this.massa;
    }

    public void setMassa(double massa) {
        this.massa = massa;
    }

    public double getPureza() {
        return this.pureza;
    }

    public void setPureza(double pureza) {
        this.pureza = pureza;
    }
}

class MisturaAlquimica {
    private Ingrediente ingrediente1;
    private Ingrediente ingrediente2;
    private Ingrediente ingrediente3;

    public MisturaAlquimica(Ingrediente ingrediente1, Ingrediente ingrediente2, Ingrediente ingrediente3) {
        this.ingrediente1 = ingrediente1;
        this.ingrediente2 = ingrediente2;
        this.ingrediente3 = ingrediente3;
    }

    public double calcularPurezaFinal() {
        double somaPesos = (this.ingrediente1.getMassa() * this.ingrediente1.getPureza())
                         + (this.ingrediente2.getMassa() * this.ingrediente2.getPureza())
                         + (this.ingrediente3.getMassa() * this.ingrediente3.getPureza());

        double massaTotal = this.ingrediente1.getMassa() 
                          + this.ingrediente2.getMassa() 
                          + this.ingrediente3.getMassa();

        return somaPesos / massaTotal;
    }

    public Ingrediente getIngrediente1() {
        return this.ingrediente1;
    }

    public void setIngrediente1(Ingrediente ingrediente1) {
        this.ingrediente1 = ingrediente1;
    }

    public Ingrediente getIngrediente2() {
        return this.ingrediente2;
    }

    public void setIngrediente2(Ingrediente ingrediente2) {
        this.ingrediente2 = ingrediente2;
    }

    public Ingrediente getIngrediente3() {
        return this.ingrediente3;
    }

    public void setIngrediente3(Ingrediente ingrediente3) {
        this.ingrediente3 = ingrediente3;
    }
}






/*
-----------------
Samples Input
-----------------
100.0 80.0
50.0 50.0
200.0 95.0


-----------------
Samples Output
-----------------
84.285714

*/

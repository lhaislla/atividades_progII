import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class registro_de_receitas_duplicadas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }
        String linha1 = scanner.nextLine().trim();

        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }
        String linha2 = scanner.nextLine().trim();

        Receita receita1 = criarReceitaDeLinha(linha1);
        Receita receita2 = criarReceitaDeLinha(linha2);

        if (receita1.equals(receita2)) {
            System.out.println("Receitas identicas");
        } else {
            System.out.println("Receitas diferentes");
        }

        scanner.close();
    }

    private static Receita criarReceitaDeLinha(String linha) {
        String[] partes = linha.split(",");
        String nome = partes[0].trim();
        int tempoPreparo = Integer.parseInt(partes[1].trim());
        String[] ingredientes = new String[3];
        ingredientes[0] = partes[2].trim();
        ingredientes[1] = partes[3].trim();
        ingredientes[2] = partes[4].trim();

        return new Receita(nome, tempoPreparo, ingredientes);
    }
}

class Receita {
    private String nome;
    private int tempoPreparo;
    private String[] ingredientes;

    public Receita(String nome, int tempoPreparo, String[] ingredientes) {
        this.nome = nome;
        this.tempoPreparo = tempoPreparo;
        this.ingredientes = ingredientes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Receita outra = (Receita) obj;
        return Objects.equals(this.nome, outra.nome) && Arrays.equals(this.ingredientes, outra.ingredientes);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(this.nome);
        result = 31 * result + Arrays.hashCode(this.ingredientes);
        return result;
    }
}



/*
Caso 1: 
-----------------
Samples Input
-----------------

Bolo de Cenoura,50,Cenoura,Oleo,Farinha
Bolo de Chocolate,60,Farinha,Ovo,Chocolate


-----------------
Samples Output
-----------------
Receitas diferentes


*/


/*
Caso 2: 
-----------------
Samples Input
-----------------


Bolo de Chocolate,60,Farinha,Ovo,Chocolate
Bolo de Chocolate,75,Farinha,Ovo,Chocolate


-----------------
Samples Output
-----------------
Receitas identicas


*/
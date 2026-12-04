import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class relatorio_de_itens_magicos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine().trim();
            if (linha.isEmpty()) {
                continue;
            }

            String[] partes = linha.split(";");
            if (partes.length == 3) {
                String nome = partes[0].trim();
                int poder = Integer.parseInt(partes[1].trim());
                String raridade = partes[2].trim();

                ItemMagico item = new ItemMagico(nome, poder, raridade);
                System.out.println(item);
            }
        }

        scanner.close();
    }
}

class ItemMagico {
    private String nome;
    private int poder;
    private String raridade;

    public ItemMagico(String nome, int poder, String raridade) {
        this.nome = nome;
        this.poder = poder;
        this.raridade = raridade;
    }

    @Override
    public String toString() {
        return "[" + this.nome + "] (Poder: " + this.poder + ", Raridade: " + this.raridade + ")";
    }
}



/*
-----------------
Samples Input
-----------------

Espada Vorpal;50;Lendária


-----------------
Samples Output
-----------------

[Espada Vorpal] (Poder: 50, Raridade: Lendária)

*/
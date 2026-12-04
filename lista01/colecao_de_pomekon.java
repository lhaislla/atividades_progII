import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class colecao_de_pomekon {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int n = entrada.nextInt();
        
        Set<String> pomekons = new HashSet<>();
        
        for (int i = 0; i < n; i++) {
            pomekons.add(entrada.next());
        }
        
        System.out.println("Falta(m) " + (151 - pomekons.size()) + " pomekon(s).");
        entrada.close();
    }
}


//Exemplo de Entrada 1

// 7
// Charmander
// Caterpie
// Pidgeot
// Rattata
// Zubat
// Zubat
// Zubat

//Exemplo de Saída  1
// Falta(m) 146 pomekon(s).



//Exemplo de Entrada 2

// 8
// Zubat
// Zubat
// Zubat
// Zubat
// Zubat
// Zubat
// Zubat
// Zubat

//Exemplo de Saída  2
// Falta(m) 150 pomekon(s).
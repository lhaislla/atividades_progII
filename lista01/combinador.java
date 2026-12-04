import java.io.IOException;
import java.util.Scanner;

public class combinador{
 
    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);
        int n = entrada.nextInt();

        for (int i = 0; i < n; i++) {
            String s1 = entrada.next();
            String s2 = entrada.next();

            String resultado = "";

            int maiorTamanho = Math.max(s1.length(), s2.length());

            for (int j = 0; j < maiorTamanho; j++) {
                if (j < s1.length()) {
                    resultado += s1.charAt(j);
                }
                if (j < s2.length()) {
                    resultado += s2.charAt(j);
                }
            }
            System.out.println(resultado);
        }
        entrada.close();
    }
 
}

// Exemplo de entrada: 
// 2
// Tpo oCder
// aa bb

// Exemplo de Saída
// TopCoder
// abab
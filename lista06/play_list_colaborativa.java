import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class play_list_colaborativa {

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int n = entrada.nextInt();
            entrada.nextLine();

            List<String> playlist = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                String linha = entrada.nextLine().trim();

                if (linha.startsWith("ADD ")) {
                    String musica = linha.substring(4);
                    playlist.add(musica);
                } else if (linha.startsWith("REM ")) {
                    String musica = linha.substring(4);
                    playlist.remove(musica);
                }
            }

            if (playlist.isEmpty()) {
                System.out.println("Playlist vazia.");
            } else {
                for (String musica : playlist) {
                    System.out.println(musica);
                }
            }
        }

        entrada.close();
    }

}


/*
Playlist Colaborativa

Problema
Você e seus amigos estão criando uma playlist colaborativa para a festa do final de semestre. Para organizar, vocês decidiram criar um programa simples que gerencia a lista de músicas. O programa deve permitir duas operações: ADD, para adicionar uma nova música ao final da playlist, e REM, para remover uma música específica da lista. Ao final de todas as operações, o programa deve imprimir a playlist final.



Entrada
 A entrada começa com um inteiro N (1 ≤ N ≤ 200), o número de operações a serem realizadas. As N linhas seguintes descrevem as operações. Cada operação começa com uma string: "ADD" ou "REM", seguida por um espaço e o nome da música (que pode conter espaços). Se a operação for REM e a música não estiver na lista, nada acontece.



Saída
Ao final de todas as operações, a saída deve ser a lista de músicas na playlist, uma por linha, na ordem em que se encontram. Se a playlist estiver vazia, imprima "Playlist vazia." (com ponto final).


*/



/*
-----------------
Samples Input
-----------------
5
ADD Bohemian Rhapsody
ADD Hotel California
ADD Stairway to Heaven
REM Stairway to Heaven
ADD Smells Like Teen Spirit


-----------------
Samples Output
-----------------
Bohemian Rhapsody
Hotel California
Smells Like Teen Spirit
*/
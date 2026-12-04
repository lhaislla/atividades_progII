import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Obtendo_Ouro{
    public static void main(String[] args) throws IOException {
        Scanner entrada = new Scanner(System.in);
        
        if (!entrada.hasNextInt()) return;
        
        int w = entrada.nextInt(); 
        int h = entrada.nextInt(); 
        
        char[][] mapa = new char[h][w];
        int startX = -1, startY = -1;

        for (int i = 0; i < h; i++) {
            String linha = entrada.next();
            for (int j = 0; j < w; j++) {
                mapa[i][j] = linha.charAt(j);
                if (mapa[i][j] == 'P') {
                    startX = i;
                    startY = j;
                }
            }
        }
        
        boolean[][] visitado = new boolean[h][w];
        int ourosColetados = 0;
        
        Queue<int[]> fila = new LinkedList<>();
        fila.add(new int[]{startX, startY});
        visitado[startX][startY] = true;
        
        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};
        
        while (!fila.isEmpty()) {
            int[] atual = fila.poll();
            int r = atual[0];
            int c = atual[1];
            
            if (mapa[r][c] == 'G') {
                ourosColetados++;
            }
            
            if (temArmadilhaAdjacente(mapa, r, c, h, w)) {
                continue;
            }
            
            for (int i = 0; i < 4; i++) {
                int nr = r + dRow[i];
                int nc = c + dCol[i];
                
                if (nr >= 0 && nr < h && nc >= 0 && nc < w) {
                    if (!visitado[nr][nc] && mapa[nr][nc] != '#') {
                        visitado[nr][nc] = true;
                        fila.add(new int[]{nr, nc});
                    }
                }
            }
        }
        
        System.out.println(ourosColetados);
        entrada.close();
    }
    
    private static boolean temArmadilhaAdjacente(char[][] mapa, int r, int c, int h, int w) {
        if (r > 0 && mapa[r - 1][c] == 'T') return true;
        if (r < h - 1 && mapa[r + 1][c] == 'T') return true;
        if (c > 0 && mapa[r][c - 1] == 'T') return true;
        if (c < w - 1 && mapa[r][c + 1] == 'T') return true;
        return false;
    }
}



/* 

Enunciado: Obtendo Ouro

Nós estamos construindo um jogo de computador old-school. É um simples jogo de aventura baseado em textos onde você anda por aí e encontra tesouros, evitando cair em armadilhas.

Ele é jogado em uma grid retangular e a jogadora obtém informações muito limitadas sobre seus arredores. O jogo consistirá na jogadora se movendo pelo grid pelo tempo que ela quiser (ou até ela cair em uma armadilha). A jogadora pode mover para cima, baixo, esquerda e direita (mas não na diagonal). Ela obterá ouro se ela estiver no mesmo quadrado em que o ouro está. Se a jogadora estiver próxima (ou seja, no lado de cima, baixo, esquerda ou direita de) uma ou mais armadilhas, ela vai “sentir uma corrente de ar”, mas não saberá de qual direção esta corrente vem, ou de quantas armadilhas ela está perto. Se ela tentar se mover para um quadrado que contém uma parede, ela será notificada que há uma parede naquela direção e permanecerá onde ela estava antes.

Para fins de pontuação, nós queremos mostrar à jogadora quantos ouros ela poderia ter obtido com segurança. Isto é, quantos ouros uma jogadora pode conseguir jogando com uma ótima estratégia e sempre tendo certeza de que aquele quadrado que ela se mover é seguro. A jogadora não tem acesso ao mapa e os mapas são gerados aleatoriamente para cada jogo, de modo que ela não possua nenhum conhecimento prévio do jogo.

Entrada
A primeira linha contém dois inteiros positivos W e H, sendo nenhum deles menor que 3 ou maior que 50, assumindo a largura e a altura do mapa respectivamente. As próximas H linhas contém W caracteres cada, que são os quadrados do mapa. Os símbolos que podem aparecer no mapa são os seguintes:

                P – A posição inicial da jogadora

                G – Uma pepita de ouro

                T – Uma armadilha

                # – Uma parede

    . – Um chão normal

Haverá apenas um único ‘P’ no mapa, e a borda do mapa sempre conterá paredes.

Saída
Imprima o número de pepitas de ouro que a jogadora consegue sem o risco de cair em uma armadilha.

Exemplo de Entrada:
7 4
#######
#P.GTG#
#..TGG#
#######

Exemplo de Saída: 
1

Exemplo de Entrada:

8 6
########
#...GTG#
#..PG.G#
#...G#G#
#..TG.G#
########

Exemplo de Saída: 
4

*/
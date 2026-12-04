import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class organizando_estante_de_livros {

    static class Livro {
        private String titulo;
        private String autor;
        private int ano;

        public Livro(String titulo, String autor, int ano) {
            this.titulo = titulo;
            this.autor = autor;
            this.ano = ano;
        }

        public String getTitulo() {
            return this.titulo;
        }

        public String getAutor() {
            return this.autor;
        }

        public int getAno() {
            return this.ano;
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int n = entrada.nextInt();
            entrada.nextLine();

            List<Livro> estante = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                String linha = entrada.nextLine();
                String[] partes = linha.split("@");

                String titulo = partes[0].trim();
                String autor = partes[1].trim();
                int ano = Integer.parseInt(partes[2].trim());

                estante.add(new Livro(titulo, autor, ano));
            }

            Collections.sort(estante, new Comparator<Livro>() {
                @Override
                public int compare(Livro l1, Livro l2) {
                    return l1.getTitulo().compareToIgnoreCase(l2.getTitulo());
                }
            });

            for (Livro livro : estante) {
                System.out.println("Título: " + livro.getTitulo() + ", Autor: " + livro.getAutor() + ", Ano: " + livro.getAno());
            }
        }

        entrada.close();
    }

}



/*
Organizando a Estante de Livros

Problema
Você é um bibliotecário apaixonado e decidiu organizar uma de suas estantes. Para isso, precisa criar um programa que cadastre alguns livros e, em seguida, os liste em ordem alfabética pelo título. Cada livro possui um título, um autor e um ano de publicação. Seu desafio é usar uma ArrayList para armazenar objetos Livro e, depois, ordená-la antes de exibir os dados de cada livro.



Entrada
A entrada começa com um inteiro N (1 ≤ N ≤ 50), o número de livros a serem cadastrados. As N linhas seguintes contêm os dados de cada livro. Cada linha é composta pelo título (que pode conter espaços), seguido pelo caractere '@', o nome do autor (que pode conter espaços), seguido por '@' e o ano de publicação (um inteiro).



Saída
A saída deve listar os N livros em ordem alfabética de título. Para cada livro, imprima no formato: "Título: [Título do Livro], Autor: [Nome do Autor], Ano: [Ano de Publicação]". Cada livro deve ser impresso em uma nova linha.

*/



/*
-----------------
Samples Input
-----------------
3
O Senhor dos Aneis @ J.R.R. Tolkien @ 1954
Dom Casmurro @ Machado de Assis @ 1899
O Guia do Mochileiro das Galaxias @ Douglas Adams @ 1979


-----------------
Samples Output
-----------------
Título: Dom Casmurro, Autor: Machado de Assis, Ano: 1899
Título: O Guia do Mochileiro das Galaxias, Autor: Douglas Adams, Ano: 1979
Título: O Senhor dos Aneis, Autor: J.R.R. Tolkien, Ano: 1954

*/
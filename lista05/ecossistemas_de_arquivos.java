import java.io.IOException;
import java.util.Scanner;

public class Main {

    interface ILegivel {
        String ler();
    }

    interface IExecutavel {
        String executar();
    }

    interface IExtraivel {
        String extrair();
    }

    static abstract class Arquivo {
        protected String nome;
        protected int tamanhoKB;

        public Arquivo(String nome, int tamanhoKB) {
            this.nome = nome;
            this.tamanhoKB = tamanhoKB;
        }

        public String getNome() {
            return this.nome;
        }
    }

    static class ArquivoTexto extends Arquivo implements ILegivel {
        public ArquivoTexto(String nome, int tamanhoKB) {
            super(nome, tamanhoKB);
        }

        @Override
        public String ler() {
            return "Lendo o conteudo do arquivo " + this.nome;
        }
    }

    static class ArquivoBinario extends Arquivo implements IExecutavel {
        public ArquivoBinario(String nome, int tamanhoKB) {
            super(nome, tamanhoKB);
        }

        @Override
        public String executar() {
            return "Executando o binario " + this.nome;
        }
    }

    static class ArquivoCompactado extends Arquivo implements ILegivel, IExtraivel {
        public ArquivoCompactado(String nome, int tamanhoKB) {
            super(nome, tamanhoKB);
        }

        @Override
        public String ler() {
            return "Lendo a lista de arquivos dentro de " + this.nome;
        }

        @Override
        public String extrair() {
            return "Extraindo todos os arquivos de " + this.nome;
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNext()) {
            String tipo = entrada.next().toLowerCase();
            String nome = entrada.next();
            int tamanhoKB = entrada.nextInt();
            String acao = entrada.next().toUpperCase();

            Arquivo arquivo = null;

            if (tipo.equals("texto")) {
                arquivo = new ArquivoTexto(nome, tamanhoKB);
            } else if (tipo.equals("binario")) {
                arquivo = new ArquivoBinario(nome, tamanhoKB);
            } else if (tipo.equals("compactado")) {
                arquivo = new ArquivoCompactado(nome, tamanhoKB);
            }

            if (arquivo != null) {
                if (acao.equals("LER")) {
                    if (arquivo instanceof ILegivel) {
                        System.out.println(((ILegivel) arquivo).ler());
                    } else {
                        System.out.println("Acao invalida para este tipo de arquivo.");
                    }
                } else if (acao.equals("EXECUTAR")) {
                    if (arquivo instanceof IExecutavel) {
                        System.out.println(((IExecutavel) arquivo).executar());
                    } else {
                        System.out.println("Acao invalida para este tipo de arquivo.");
                    }
                } else if (acao.equals("EXTRAIR")) {
                    if (arquivo instanceof IExtraivel) {
                        System.out.println(((IExtraivel) arquivo).extrair());
                    } else {
                        System.out.println("Acao invalida para este tipo de arquivo.");
                    }
                }
            }
        }

        entrada.close();
    }

}

/*
Ecossistema de Arquivos


Problema
 Você está desenvolvendo um sistema de gerenciamento de arquivos para um novo sistema operacional. Arquivos têm um nome e tamanho (em KB), mas diferentes tipos de arquivos têm capacidades distintas. Um arquivo de texto pode ser lido, um executável pode ser rodado e um arquivo compactado pode ser extraído.

Modele o sistema da seguinte forma:

Uma classe abstrata Arquivo com atributos nome (String) e tamanhoKB (int), e um construtor para inicializá-los.
Uma interface ILegivel com um método ler() que retorna uma String.
Uma interface IExecutavel com um método executar() que retorna uma String.
Uma interface IExtraivel com um método extrair() que retorna uma String.
Crie três classes concretas que herdam de Arquivo:

ArquivoTexto: Implementa ILegivel. O método ler() retorna "Lendo o conteudo do arquivo [nome]".
ArquivoBinario: Implementa IExecutavel. O método executar() retorna "Executando o binario [nome]".
ArquivoCompactado: Implementa ILegivel e IExtraivel. O método ler() retorna "Lendo a lista de arquivos dentro de [nome]". O método extrair() retorna "Extraindo todos os arquivos de [nome]".
O programa receberá o tipo do arquivo, nome, tamanho e uma ação. Você deve criar o objeto correto e tentar executar a ação, imprimindo o resultado. Se a ação não for compatível com o tipo de arquivo, imprima "Acao invalida para este tipo de arquivo."



Entrada
A entrada é uma única linha contendo:

Tipo do arquivo (String: "texto", "binario", "compactado")
Nome do arquivo (String sem espaços)
Tamanho em KB (int)
Ação a ser realizada (String: "LER", "EXECUTAR", "EXTRAIR")


Saída
A saída é uma única linha contendo o resultado da operação ou a mensagem de erro.



*/



/*
-----------------
Samples Input
-----------------
compactado backup.zip 1024 EXTRAIR
-----------------
Samples Output
-----------------
Extraindo todos os arquivos de backup.zip

*/
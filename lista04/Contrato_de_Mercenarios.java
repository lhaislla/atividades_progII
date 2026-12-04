import java.io.IOException;
import java.util.Scanner;

public class Main {

    interface Espiao {
        String infiltrar();
    }

    interface Sabotador {
        String desarmarBomba();
    }

    static abstract class Agente {
        protected String nome;

        public Agente(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return this.nome;
        }
    }

    static class Infiltrador extends Agente implements Espiao {
        public Infiltrador(String nome) {
            super(nome);
        }

        @Override
        public String infiltrar() {
            return this.nome + ": Coletando informacoes secretas... Missao bem-sucedida.";
        }
    }

    static class Engenheiro extends Agente implements Sabotador {
        public Engenheiro(String nome) {
            super(nome);
        }

        @Override
        public String desarmarBomba() {
            return this.nome + ": Bomba desarmada com sucesso a 1 segundo do fim!";
        }
    }

    static class AgenteEspecial extends Agente implements Espiao, Sabotador {
        public AgenteEspecial(String nome) {
            super(nome);
        }

        @Override
        public String infiltrar() {
            return this.nome + ": Coletando informacoes secretas... Missao bem-sucedida.";
        }

        @Override
        public String desarmarBomba() {
            return this.nome + ": Bomba desarmada com sucesso a 1 segundo do fim!";
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner entrada = new Scanner(System.in);

        if (entrada.hasNextInt()) {
            int n = entrada.nextInt();

            for (int i = 0; i < n; i++) {
                String tipo = entrada.next().toLowerCase();
                String nome = entrada.next();
                String missao = entrada.next().toUpperCase();

                Agente agente = null;

                if (tipo.equals("infiltrador")) {
                    agente = new Infiltrador(nome);
                } else if (tipo.equals("engenheiro")) {
                    agente = new Engenheiro(nome);
                } else if (tipo.equals("agenteespecial")) {
                    agente = new AgenteEspecial(nome);
                }

                if (agente != null) {
                    if (missao.equals("ESPIONAGEM")) {
                        if (agente instanceof Espiao) {
                            System.out.println(((Espiao) agente).infiltrar());
                        } else {
                            System.out.println(agente.getNome() + ": Nao possui a habilidade necessaria para a missao de " + missao + ".");
                        }
                    } else if (missao.equals("SABOTAGEM")) {
                        if (agente instanceof Sabotador) {
                            System.out.println(((Sabotador) agente).desarmarBomba());
                        } else {
                            System.out.println(agente.getNome() + ": Nao possui a habilidade necessaria para a missao de " + missao + ".");
                        }
                    }
                }
            }
        }

        entrada.close();
    }

}



/*
Contrato de Mercenários


Problema
Uma agência secreta precisa despachar seus agentes para diferentes tipos de missões. Os agentes possuem especialidades distintas. O Infiltrador é mestre em missões de ESPIONAGEM. O Engenheiro é perito em missões de SABOTAGEM. Já o AgenteEspecial é um profissional versátil, treinado para ambos os tipos de missão.



Sua tarefa é criar um sistema que aloca o agente certo para a missão certa. Você usará interfaces para definir as habilidades. Crie uma interface Espiao com um método infiltrar() e uma interface Sabotador com um método desarmarBomba(). A classe Infiltrador implementa Espiao. A classe Engenheiro implementa Sabotador. A classe AgenteEspecial implementa ambas. O programa deve ler uma lista de missões, verificar se o agente designado possui a habilidade necessária (instanceof) e, em caso afirmativo, executar a ação.



Entrada
A primeira linha contém um inteiro N, o número de missões. As N linhas seguintes contêm, cada uma, os dados da missão:

Um String para o tipo do agente (Infiltrador, Engenheiro, AgenteEspecial).
Um String para o nome do agente.
Um String para o tipo da missão (ESPIONAGEM ou SABOTAGEM).


Saída
Para cada missão, imprima o resultado em uma nova linha:

Se o agente puder realizar a missão de espionagem: [Nome]: Coletando informacoes secretas... Missao bem-sucedida.
Se o agente puder realizar a missão de sabotagem: [Nome]: Bomba desarmada com sucesso a 1 segundo do fim!
Se o agente não tiver a habilidade necessária: [Nome]: Nao possui a habilidade necessaria para a missao de [Tipo da Missao].


*/

/*
-----------------
Samples Input
-----------------

4
Infiltrador Sam ESPIONAGEM
Engenheiro MacGyver SABOTAGEM
Infiltrador Snake SABOTAGEM
AgenteEspecial Bond ESPIONAGEM

-----------------
Samples Output
-----------------
Sam: Coletando informacoes secretas... Missao bem-sucedida.
MacGyver: Bomba desarmada com sucesso a 1 segundo do fim!
Snake: Nao possui a habilidade necessaria para a missao de SABOTAGEM.
*/


/*
Assunto: Polimorfismo e Interfaces */
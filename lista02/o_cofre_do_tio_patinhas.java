import java.util.Scanner;

public class o_cofre_do_tio_patinhas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            return;
        }

        String linhaInicial = scanner.nextLine();
        String[] partes = linhaInicial.split(",");

        String dono = partes[0].trim();
        int senhaInicial = Integer.parseInt(partes[1].trim());
        int moedasIniciais = Integer.parseInt(partes[2].trim());

        Cofre cofre = new Cofre(dono, senhaInicial, moedasIniciais);

        int n = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < n; i++) {
            String operacaoLinha = scanner.nextLine().trim();
            String[] dadosOperacao = operacaoLinha.split(",");

            String tipoOperacao = dadosOperacao[0];

            switch (tipoOperacao) {
                case "DEPOSITAR":
                    int qteDepositar = Integer.parseInt(dadosOperacao[1].trim());
                    cofre.depositar(qteDepositar);
                    break;

                case "ALTERAR":
                    int senhaAntiga = Integer.parseInt(dadosOperacao[1].trim());
                    int senhaNova = Integer.parseInt(dadosOperacao[2].trim());

                    boolean alterou = cofre.alterarSenha(senhaAntiga, senhaNova);
                    if (alterou) {
                        System.out.println("Senha alterada com sucesso!");
                    } else {
                        System.out.println("Senha antiga incorreta.");
                    }
                    break;

                case "INFO":
                    System.out.println("Dono: " + cofre.getDono() + ", Moedas: " + cofre.getMoedas());
                    break;

                default:
                    break;
            }
        }

        scanner.close();
    }
}

class Cofre {
    private String dono;
    private int senha;
    private int moedas;

    public Cofre(String dono, int senha, int moedas) {
        this.dono = dono;
        this.senha = senha;
        this.moedas = moedas;
    }

    public void depositar(int quantidade) {
        if (quantidade > 0) {
            this.moedas += quantidade;
        }
    }

    public boolean alterarSenha(int senhaAntiga, int senhaNova) {
        if (this.senha == senhaAntiga) {
            this.senha = senhaNova;
            return true;
        }
        return false;
    }

    public String getDono() {
        return this.dono;
    }

    public int getMoedas() {
        return this.moedas;
    }
}

/*
-----------------
Samples Input
-----------------
Tio Patinhas,1234,1000
4
DEPOSITAR,500
ALTERAR,4321,9999
ALTERAR,1234,9876
INFO


-----------------
Samples Output
-----------------
Senha antiga incorreta.
Senha alterada com sucesso!
Dono: Tio Patinhas, Moedas: 1500


*/
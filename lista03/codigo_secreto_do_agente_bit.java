import java.util.Scanner;

public class codigo_secreto_do_agente_bit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }

        String mensagemCriptografada = scanner.nextLine();
        DecodificadorMensagem decodificador = new DecodificadorMensagem(mensagemCriptografada);

        System.out.println(decodificador.decodificar());

        scanner.close();
    }
}

class DecodificadorMensagem {
    private String mensagemCriptografada;

    public DecodificadorMensagem(String mensagemCriptografada) {
        this.mensagemCriptografada = mensagemCriptografada;
    }

    public String decodificar() {
        String mensagemInvertida = new StringBuilder(this.mensagemCriptografada).reverse().toString();
        
        return mensagemInvertida
                .replace('4', 'a')
                .replace('3', 'e')
                .replace('1', 'i');
    }

    public String getMensagemCriptografada() {
        return this.mensagemCriptografada;
    }

    public void setMensagemCriptografada(String mensagemCriptografada) {
        this.mensagemCriptografada = mensagemCriptografada;
    }
}



/*
-----------------
Samples Input
-----------------
!odnum ,4lo


-----------------
ola, mundo!
-----------------


*/
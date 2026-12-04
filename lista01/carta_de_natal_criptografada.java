import java.io.IOException;
import java.util.Scanner;

public class carta_de_natal_criptografada {
    public static void main(String[] args) throws IOException {
        Scanner entrada = new Scanner(System.in);
        
        while (entrada.hasNextLine()) {
            String linha = entrada.nextLine();
            
            linha = linha.replace("@", "a")
                         .replace("&", "e")
                         .replace("!", "i")
                         .replace("*", "o")
                         .replace("#", "u");
                         
            System.out.println(linha);
        }
        
        entrada.close();
    }
}


/*
Exemplo de Entrada:
*! p@p@! n*&l
&st& @n* &# g*st@r!@ d& g@nh@r #m c*mp#t@d*r p@r@ p*d&r @pr&nd&r @ pr*gr@m@r p@r@ p*d&r @j#d@r * s&nh*r @ r&s*lv&r * &n!gm@ d@ m!nh@ c@rt!nh@ n* @n* q#& v&m
&sp&r* q#& * s&nh*r t&nh@ g*st@d* d* m&# d&s@f!*
f&l!z n@t@l

Exemplo de Saída:
oi papai noel
este ano eu gostaria de ganhar um computador para poder aprender a programar para poder ajudar o senhor a resolver o enigma da minha cartinha no ano que vem
espero que o senhor tenha gostado do meu desafio
feliz natal
*/
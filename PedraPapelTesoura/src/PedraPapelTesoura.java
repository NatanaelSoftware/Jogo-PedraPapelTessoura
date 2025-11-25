import java.util.Scanner;
import java.util.Random;
public class PedraPapelTesoura{
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String jogador1 = "";
        String jogadorComputador = "";
        int escolhaJogador;

        //estrada de dadps
        System.out.println("===== ESCOLHA UMA OPÇÂO =====");
        System.out.println("1 - Pedra");
        System.out.println("2 - Papel");
        System.out.println("3 - Tesoura");
        System.out.print("Sua Escolha: ");
        escolhaJogador = sc.nextInt();


        //escolha do jogador 1
        switch (escolhaJogador) {
            case 1:
                jogador1 = "Pedra";
                break;
            case 2:
                jogador1 = "Papel";
            break;
            case 3: 
                jogador1 = "Tesoura";
                break;
            default:
            System.out.println("Valor inválido");
            sc.close();
                return;
        }


        //escolha do computador
        int escolha = random.nextInt(3) + 1;

        switch (escolha) {
            case 1:
                jogadorComputador = "Pedra";
                break;
            case 2:
                jogadorComputador = "Papel";
                break;
            case 3:
                jogadorComputador = "Tesoura";
                break;
        }


        //resultado da escolha dos jogadores 
        System.out.println("jogador 1 escolheu: " + escolhaJogador);
        System.out.println("Computador escolheu: " + jogadorComputador);

        //estrutura de desisão
        if (jogador1.equals(jogadorComputador)){
            System.out.println("o jogo deu Empate!");
        }else if (jogador1.equals("Pedra") && jogadorComputador.equals("Tesoura") ){
            System.out.println("Jogador 1 venceu, Pedra vence Tesoura!");
        }else if (jogador1.equals("Tesoura") && jogadorComputador.equals("Papel")){
            System.out.println("Jogador 1 venceu, Tesoura vence papel!");
        }else if (jogador1.equals("Papel") && jogadorComputador.equals("Pedra")){
            System.out.println("Jogador 1 venceu, Papel vence pedra!");
        }else {
            System.out.println("Computador venceu!!");
        }

        sc.close();
    }
}

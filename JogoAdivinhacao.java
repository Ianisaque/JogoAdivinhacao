
import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {

    public static void main(String[] args) {

        System.out.println("====== JOGO DE ADIVINHACAO ======");
        System.out.println("=================================");
        System.out.println("Tente descobrir o número secreto.");

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String jogarNovamente;

        do {                
            System.out.println("O número está entre 1 e 100.");

            int numeroSecreto = random.nextInt(100) + 1;

            System.out.print("Digite seu palpite: ");
            int palpite = scanner.nextInt();

            while (palpite < 1 || palpite > 100) {

                System.out.println("Número inválido! Digite entre 1 e 100.");

                System.out.print("Digite seu palpite: ");

                palpite = scanner.nextInt();

            }
            
            int tentativas = 1;
            
            
            while (palpite != numeroSecreto) {

                if (palpite < numeroSecreto) {

                    System.out.println("Tente um número maior!");

                } else {

                    System.out.println("Tente um número menor!");

                }

                System.out.print("Digite outro palpite: ");

                
                palpite = scanner.nextInt();

                while (palpite < 1 || palpite > 100) {

                    System.out.println("Número inválido! Digite entre 1 e 100.");

                    System.out.print("Digite outro palpite: ");

                    palpite = scanner.nextInt();

                }

                tentativas++;

            }


            System.out.println("Parabéns! Você acertou!");
            System.out.println("Total de tentativas: " + tentativas);
            
            
            System.out.print("Deseja jogar novamente? (s/n): ");

            jogarNovamente = scanner.next();

            while (!jogarNovamente.equalsIgnoreCase("s") &&
                !jogarNovamente.equalsIgnoreCase("n")) {

                System.out.println("Resposta inválida! Digite s ou n.");

                System.out.print("Deseja jogar novamente? (s/n): ");

                jogarNovamente = scanner.next();

            }


        } while (jogarNovamente.equalsIgnoreCase("s"));

        System.out.println("Obrigado por jogar!");

        scanner.close();

    } 

}

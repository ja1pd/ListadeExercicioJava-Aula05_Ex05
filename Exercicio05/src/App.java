// Nome: João Pedro Bastos Neves
// Matrícula: 1261948367

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);

        int num;
        int soma = 0;

        System.out.print("Digite um número (0 para encerrar): ");
        num = entrada.nextInt();

        while (num != 0) {
            soma += num;

            System.out.print("Digite um número (0 para encerrar): ");
            num = entrada.nextInt();
        }
        System.out.println("Soma Total: " + soma);
        entrada.close();
    }
}

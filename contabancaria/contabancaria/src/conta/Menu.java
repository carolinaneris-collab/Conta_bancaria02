package conta;

import java.util.Scanner;
import conta.model.Conta; // Importando a classe que você criou na outra pasta!

public class Menu {
    public static void main(String[] args) {
        
        Scanner leia = new Scanner(System.in);
        
        // TESTE DA TASK 02: Criando um objeto da classe Conta
        Conta c1 = new Conta(1, 123, 1, "Vitória Neris", 10000.0f);
        c1.visualizar(); // Isso vai mostrar os dados no console

        int opcao;

        while (true) {
            System.out.println(Cores.TEXT_YELLOW + Cores.ANSI_BLACK_BACKGROUND + "*****************************************************");
            System.out.println("                BANCO DO BRAZIL COM Z                ");
            System.out.println("*****************************************************");
            System.out.println("            1 - Criar Conta                          ");
            System.out.println("            2 - Listar todas as Contas               ");
            System.out.println("            0 - Sair                                 ");
            System.out.println("*****************************************************" + Cores.TEXT_RESET);

            opcao = leia.nextInt();

            if (opcao == 0) {
                System.out.println("\nBanco do Brazil com Z - O seu Futuro começa aqui!");
                leia.close();
                System.exit(0);
            }
        }
    }
}
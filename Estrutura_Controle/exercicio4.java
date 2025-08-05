package Estrutura_Controle;
import java.util.Scanner;


public class exercicio4 {

    public static void main(String[] args){
        /*
         * Escreva um código onde o usuário informa um número inicial, posteriormente
         *  irá informar outros N números, a execução do código irá continuar até que
         *  o número informado dividido pelo primeiro número tenha resto diferente de 0
         *  na divisão, números menores que o primeiro número devem ser ignorados
         */
        // declarando o scanner para receber entradas do terminal
        var scanner= new Scanner(System.in);
        // Pedido de entrada
        System.out.println("Informe um número:");
        // declarando a variavel number para capturar o resultado
        var number= scanner.nextInt();
        var KeepVerify= true;
        while (KeepVerify) {
            System.out.println("Informe o número para a verificação");
            var toVerify= scanner.nextInt();
            if (toVerify < number) {
                System.out.printf("Informe um número maior que %s\n", number);
                continue;
            }
            var result= toVerify % number;
            KeepVerify= result == 0;
            System.out.printf("%s %% %s = %s\n", toVerify, number, result);
            scanner.close();

            
        }

    }
    
}

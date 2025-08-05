package Estrutura_Controle;

import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args){
        /*
         * Escreva um código onde o usuário entra com um número e seja gerada
         *  a tabuada de 1 até 10 desse número;
         */
        var scanner= new Scanner(System.in);
        // pedir a entrada
        System.out.printf("Insira um número:");
        // definir a variavel
        var numero= scanner.nextInt();
        // reafirma qual a tabuada pedida
        System.out.printf("Tabuada de "+ numero + ":\n");
        // estrutura para interar do numero 10 ate o 0 incrementando na variavel i
        for (int i = 0; i <= 10; i++){
            // fazendo a multiplicação
            System.out.println(numero + "x" + i + "=" + (numero * i));

        }
        scanner.close();
    }
    
}

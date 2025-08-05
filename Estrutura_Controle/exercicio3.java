package Estrutura_Controle;

import java.util.Scanner;

public class exercicio3 {
    /*
     * Escreva um código que o usuário entre com um primeiro número, um segundo 
     * número maior que o primeiro e escolhe entre a opção par e impar, com isso o 
     * código deve informar todos os números pares ou ímpares (de acordo com a seleção 
     * inicial) no intervalo de números informados, incluindo os números informados e em 
     * ordem decrescente;
     */
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("Primeiro número:");
        var primeiro= scanner.nextInt();
        System.out.println("Segundo número:");
        var segundo= scanner.nextInt();
        scanner.nextLine();
        System.out.println("Escolha: 'par' ou 'impar' ");
        var escolha= scanner.nextLine().toLowerCase();

        // verificação dos números par ou impar
        switch (escolha) {
            case "par":
                for (int i = segundo; i >= primeiro; i--){
                    if ( i % 2 == 0){
                        System.out.println(i);
                    }
                }
                break;
        
            case "impar":
                for(int i = segundo; i >= primeiro; i--) {
                    if (i % 2 != 0) {
                        System.out.println(i);
                    }
                }
                break;
            default:
                System.out.println("Opção inválida. Escolha apenas 'par' ou 'impar' ");
        }
        scanner.close();
    }
}

package fundamentos;

import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args){
/*
 * Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença 
 * de idade entre elas
 */
        Scanner scanner= new Scanner(System.in);
        System.out.println("Digite o nome da primeira pessoa:");
        var nome1= scanner.nextLine();

        System.out.println("Qual a idade:");
        var idade1= scanner.nextInt();
        scanner.nextLine(); //limpar o buffer

        System.out.println("Nome da segunda pessoa:");
        var nome2= scanner.nextLine();
        System.out.printf("Idade da pessoa:");
        var idade2= scanner.nextInt();
        var diferença= Math.abs(idade1 - idade2);// diferença possitiva
        System.out.printf("A diferença de idade entre %s e %s é de %d anos.",nome1,nome2,diferença);
        scanner.close();

    }
    
}

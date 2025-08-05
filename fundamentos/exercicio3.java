package fundamentos;

import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args){
        /*
         * Escreva um código que receba a base e a altura de um retângulo, 
         * calcule sua área e exiba na tela
        fórmula: área=base X altura*/
        Scanner scanner= new Scanner(System.in);
        System.out.printf("Insira a base do retângulo:");
        var base= scanner.nextInt();
        System.out.printf("Insira a altura do retangulo:");
        var altura= scanner.nextInt();
        var area= base * altura;
        System.out.printf("Somando a base: %d com a altura: %d temos uma área de: %d",base,altura,area);
        scanner.close();
    }
    
}

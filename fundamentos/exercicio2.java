package fundamentos;

import java.util.Scanner;

/**
 * Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área 
 * e exiba na tela fórmula: área=lado X lado
*/
public class exercicio2 {
    public static void main(String[] args){
        
        Scanner entrada= new Scanner(System.in);
        System.out.println("Digite o tamanho do lado do quadrado:");
        var lado= entrada.nextInt();
        var area= lado * lado;
        System.out.printf("O tamnho da àrea do quadrado é de %d", area);
        entrada.close();



    }

    
}

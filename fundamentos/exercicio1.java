
package fundamentos;
import java.util.Scanner;
import java.time.OffsetDateTime;


/*Escreva um código que receba o nome e o ano de nascimento
 de alguém e imprima na tela a seguinte mensagem:
  "Olá 'Fulano' você tem 'X' anos"
*/
public class exercicio1 {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        var baseyear= OffsetDateTime.now().getYear();
        System.out.println("Informe seu nome:");
        var nome = scanner.next();
        System.out.println("Infome o seu ano de nascimento:");
        var ano_nascimento= scanner.nextInt();
        var ano_atual=  baseyear - ano_nascimento;
        System.out.printf("Olá %s voçê tem %s anos\n",nome, ano_atual );
        scanner.close();

    }
    
}

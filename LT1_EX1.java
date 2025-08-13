/*Programador: Bruno Lira
 * Data: 12/08/2025
 * Desafio: Criar uma aplicação em Java que tenha uma função recursiva
            que calcule o somatório do N primeiros números naturais
            (a função deve retornar zero para números negativos)
  - O Código deve apresentar, em formato de comentário, como foi definida
    a condição de parada;
  - O Código deve apresentar, em formato de comentário, como foi definida
    a relação de chamada dos passos;
*/
package Lista1;
import java.util.Scanner;

public class LT1_EX1 {
    public static void main (String[] args){
        Scanner ler = new Scanner (System.in);
        System.out.println("Vamos fazer uma soma até qual elemento?");
        int num = ler.nextInt();
        int res = RecursivaSoma(num);
        System.out.println(res);
    }
    
    public static int RecursivaSoma (int n){
        if (n <= 0){
            return 0;
        } else {
            int soma = n;
            return soma + RecursivaSoma(n-1);
          } 
    }
    
    
}

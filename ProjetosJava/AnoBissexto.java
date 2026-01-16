package ProjetosJava;

import java.util.Scanner;

public class AnoBissexto {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o ano que você quer saber se é Bissexto:\n");
        int ano = scanner.nextInt();

         if((ano % 4 ==0 && ano % 100 != 0) || ano % 400 ==0){
            System.out.printf(" %d é SIM  um ano BISSEXTO.\n", ano);
         }else{
            System.out.printf("%d NÃO é um ano BISSEXTO.\n", ano);
         }
         scanner.close();
    }
    
}

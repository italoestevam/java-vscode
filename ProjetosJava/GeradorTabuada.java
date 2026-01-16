package ProjetosJava;

import java.util.Scanner;

public class GeradorTabuada {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Por favor, qual tabuada você quer ver ?");
        int num = scanner.nextInt();

        for(int i=1; i<11; i++){
            int valor = num*i;
            System.out.println(num + " X " + i + " = " + valor);
        }
        scanner.close();
    }
}

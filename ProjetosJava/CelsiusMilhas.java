package ProjetosJava;

import java.util.Scanner;

public class CelsiusMilhas {
    
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        double conversaoGreaus ;
        double conversaoMilhas;

        System.out.println("Quantos graus Celsius para Fahrenheit ?");
        double cles= scanner.nextDouble();
        System.out.println("Quantos KM quer converter para milhas ? ");
        double km = scanner.nextDouble();

        conversaoGreaus = (cles*1.8) + 32;
        conversaoMilhas = km * 0.621371;

        System.out.printf("%.0f  graus Celsius equivale a %.0f graus Fahrenheit. \n", cles,conversaoGreaus);
        System.out.printf("%.0f KM equivale a %.2f Milhas. \n", km, conversaoMilhas);
        scanner.close();
        
    }
    
}

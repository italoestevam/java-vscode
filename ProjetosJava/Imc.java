package ProjetosJava;

import java.util.Scanner;

public class Imc {
    public static void main(String[] args) {
        
        var scanner = new Scanner(System.in);

        double res;
        double total;
        System.out.println("Olá, digite seu nome por favor: ");
        String nome= scanner.nextLine();
        System.out.println("Tudo bem " + nome + " ?  me diga a sua altura:");
        double alt = scanner.nextDouble();
        System.out.println("Agora " + nome + " me diga o seu peso:");
        double peso= scanner.nextDouble();

        res = alt*2;
        total= peso /res;

        System.out.printf("%s, sua altura é %.2f  e seu peso é %.2f.\n", nome, alt,peso);
        System.out.printf("Seu IMC é  %.2f\n" , total);
        if(total<18.5){
            System.out.println("ABAIXO DO PESO.");
        }else if (total >=18.5 && total <= 24.9 ) {
            System.out.println("PESO NORMAL.");
        }else if( total >= 25.0 && total <=29.9) {
            System.out.println("SOBREPESO.");
        }else{
            System.out.println("OBESIDADE.");
        }
        scanner.close();
    }
}

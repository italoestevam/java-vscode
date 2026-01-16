package ProjetosJava;

import java.util.Scanner;

public class estoque {

    public static void main(String[] args) {
        var scanner= new Scanner(System.in);
        
        String[] produto= new String[2];
        int [] quantidade= new int [2];

        for( int i=0; i<produto.length; i++){
            System.out.println("DIGITE O PRODUTO:");
            produto[i]=scanner.nextLine();  
        
        //System.out.print("OS PRODUTOS SÃO:\n" );
        };

        for( int i= 0; i< produto.length; i++){
           // System.out.println( (i + 1 )+ "_"  +  produto[i] );
        
          for( int j=0; j<quantidade.length; j++){
           System.out.println(" QUANTAS QUANTIDADES DE " +  produto[i] + " TEM? ");
                quantidade[j]=scanner.nextInt();
          };
         

         for(int j=0; j>quantidade.length; j++){
         //System.out.println(quantidade[j] + "UNIDADES.");
         };

         System.out.println("Os produtos são:\n");
         System.out.print(" Tem " + quantidade + " quantidade de " + produto + " . \n ");
          };

        scanner.close();
      };
    };


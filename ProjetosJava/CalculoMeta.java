package ProjetosJava;
import java.util.Scanner;

public class CalculoMeta {
    public static void main(String[] args) {
      

        var teclado=  new Scanner(System.in);
         
        int contador= 1;
        System.out.println("QUAL É A SUA META A SER ATINGIDA? ");
        int meta = teclado.nextInt();
        System.out.println("QUANTO VC JÁ TEM GUARDADO?");
        int guardado= teclado.nextInt();
        int aMais=0;
        

       do{
        System.out.println(" Mês " + contador + ", você vai guardar quanto?");
        int mes= teclado.nextInt();
          guardado += mes;// acumula o valor guardado .
          contador++;

       }while(guardado< meta);

       System.out.printf("A sua meta de %d reais foi atingida , Parabens ITALO ESTEVAM.\n", meta);

       if (guardado>meta) {

        aMais=guardado-meta;
        System.out.printf("Você fez R$ %d reais a mais.\n",aMais);

       }else{
        System.out.printf("vc bateu sua meta\n");
       }
       teclado.close();
    } 
}

import java.util.Arrays;
import java.util.Scanner;


public class EJ1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double numeros[]= new double[10];

        System.out.println("Pon 10 numeros:");
        for (int i = 0; i < 10; i++) {
            numeros[i] = sc.nextDouble();
        }
        double max= numeros[0];
        double min= numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > max){
                max= numeros[i];
            }
            if (numeros[i]< min){
                min= numeros[i];
            }
        }
        System.out.println("El numero mas grande es: "+max);
        System.out.println("El numero mas pequeño es: "+min);
        System.out.println("Fin!");
    }
}
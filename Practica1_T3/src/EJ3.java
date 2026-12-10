import java.util.Scanner;

public class EJ3 {
    static char Letras[]= "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ".toCharArray();
    static Scanner sc= new Scanner(System.in);
    static int elec;
    public static void main(String[] args) {
        do{

        }while(elec==1);

        //int selec= sc.nextInt();
        //System.out.println(Letras[selec]);
    }
    public static void MostrarEjercicio(){
        System.out.println();
    }
    public static void RepetitivaLetras(){
        do {
            StringBuilder cadena= new StringBuilder();
            System.out.println("Pon el numero que quieras para elegir una letra: ");
            elec = sc.nextInt();
            cadena.append(Letras[elec]);

        }while(elec!= -1);

    }
}

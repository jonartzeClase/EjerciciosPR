import java.util.Scanner;

public class EJ7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int[][] cubo= new int[4][4];
        boolean relleno= false;
        int opcion;
        do{
            System.out.println("\n\nBIENVENIDO AL MENU:\n"+
                    "1: Rellenar matriz.\n"+
                    "2: Sumar una fila concreta.\n"+
                    "3: Sumar una columna concreta.\n+" +
                    "4: Sumar diagonal principal.\n"+
                    "5: Sumar diagonal inversa." +
                    "6: Hacer media de todos los valores(de la matriz)." +
                    "7: Salir.");
            opcion= sc.nextInt();
            if(opcion >= 2 && opcion <=6 && !relleno){
                System.out.println("Error, debes rellenar la matriz.");
            }else{
                switch (opcion){
                    case 1: rellenarMatriz();
                            break;
                    case 2: sumarFilas();
                            break;
                    case 3: sumarColumna();
                            break;
                    case 4: sumarDiagonalPrincipal();
                            break;
                    case 5: sumarDiagonalInversa();
                            break;
                    case 6: calcularMedia();
                            break;
                    case 7:
                            System.out.println("Has salido del programa, vuelve pronto!");
                            break;
                }
            }
        }while(opcion!=7);
    }

    public static void rellenarMatriz(){}
    public static void sumarFilas(){}
    public static void sumarColumna(){}
    public static void sumarDiagonalPrincipal(){}
    public static void sumarDiagonalInversa(){}
    public static void calcularMedia(){}
}

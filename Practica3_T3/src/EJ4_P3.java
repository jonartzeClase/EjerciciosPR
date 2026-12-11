import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EJ4_P3 {
    static Scanner sc;
    static Map<Integer, String> listaNums;
    public static void main(String[] args) {
        sc= new Scanner(System.in);
        listaNums= new HashMap<>();
        listaNums.put(666,"Jon");
        listaNums.put(888,"Artze");
        listaNums.put(777,"Jesus");
        listaNums.put(123,"Jone");
        boolean salir= false;
        do {
            System.out.println("Empieza a crear tu agenda:");
            int num = ponerNumeros();
            String nom = ponerNombres();
            System.out.println("Quieres ir al menu?");
            String resp= sc.nextLine();
            if (resp.equalsIgnoreCase("si")) {
                System.out.println("Yendo al menu...");
                salir = true;
            }else if (resp.equalsIgnoreCase("no")){
                System.out.println("Continua escribiendo numeros.");
            }else{
                System.out.println("Porfavor escribe si para salir.");
            }
            listaNums.put(num,nom);
        }while(!salir);
        mostrarMenu();
    }
    public static int ponerNumeros(){
        System.out.println("Dime el numero: ");
        int numero= sc.nextInt();
        sc.nextLine();
        return numero;
    }
    public static String ponerNombres(){
        System.out.println("Ahora dime el nombre: ");
        String nombre= sc.nextLine();
        return nombre;
    }
    public static void mostrarMenu(){
        System.out.println("=== Bienvenido al menu ===");
        System.out.println("""
                1- Añadir nuevo numero.
                2- Borrar un numero.
                3- Buscar un numero.
                4- Borrar por nombre.
                5- Buscar por nombre.
                6- Salir.""");
        int resp= sc.nextInt();
        switch (resp){
            case 1 -> anadirNum();
            case 2 -> borrarNum();
            case 3 -> buscarNum();
            case 4 -> borrarPorNombre();
            case 5 -> buscarPorNombre();
            case 6 ->{
                System.out.println("Saliendo...");
            }
            default -> System.out.println("Porfavor un numero existente en el menu.");
        }
    }
    public static void anadirNum(){
        System.out.println("Escribe el numero que quieras añadir.");
        int num= sc.nextInt();
        sc.nextLine();
        System.out.println("Tambien el nombre del contacto.");
        String nom= sc.nextLine();
        listaNums.put(num,nom);
        System.out.println(listaNums);
        sc.nextLine();
        mostrarMenu();
    }
    public static void borrarNum(){
        System.out.println("Escribe el numero que quieras borrar.");
        int num= sc.nextInt();
        listaNums.remove(num);
        System.out.println(listaNums);
        sc.nextLine();
        sc.nextLine();
        mostrarMenu();
    }
    public static void buscarNum(){
        System.out.println("Pon el numero que quieras buscar.");
        int num= sc.nextInt();
        System.out.println(listaNums.get(num));
    }
    public static void borrarPorNombre(){}
    public static void buscarPorNombre(){}
}

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EJ5_P3 {
    static Scanner sc;

    public static void main(String[] args) {
        sc= new Scanner(System.in);
        ArrayList<String> animalesRescatados= new ArrayList<>();
        String[] especies= {"Perro","Gato","Conejo","Loro","Tortuga"};
        Map<String,String> animalCuidador= new HashMap<>();

    }
    public static void mostrarMenu(){
        System.out.println("=== Bienvenido al menu ===");
        System.out.println("""
                1- Ver especies aceptadas.
                2- Agregar nuevo animal a rescatados.
                3- Asignar cuidador a animal.
                4- Pasar animal a cola de espera de adop.
                5- Adoptar un animal.
                6- Listar todos los animales y sus cuidadores.
                7- Salir.""");
        int resp= sc.nextInt();
        switch (resp){
            case 1 -> verEspecies();
            case 2 -> agregarNuevo();
            case 3 -> buscarNum();
            case 4 -> borrarPorNombre();
            case 5 -> buscarPorNombre();
            case 6 ->{
                System.out.println("Saliendo...");
            }
            default -> System.out.println("Porfavor un numero existente en el menu.");
        }
    }
}

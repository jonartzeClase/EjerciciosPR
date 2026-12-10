import java.util.ArrayList;
import java.util.Scanner;

public class EJ2_P2 {
    public static ArrayList<ArrayList<String>> matrizAsignaturas;
    public static ArrayList<ArrayList<Double>> matrizNotas;
    public static ArrayList<String> alumNombres;
    public static Scanner sc= new Scanner(System.in);
    public static String[] asignaturas= {"BD","ED","IPE1","PROG","DIGI","ING","LM","SOST"};
    public static void main(String[] args) {
        matrizAsignaturas= new ArrayList<>();
        matrizNotas= new ArrayList<>();
        alumNombres= new ArrayList<>();
        insertarAlumnos();

    }
    public static void insertarAlumnos(){
        for (int i = 0; i < 5; i++) {
            System.out.println("Introduce el nombre de los alumnos.");
            System.out.println("Todos en orden de lista porfavor.");
            String nomalum = sc.nextLine();
            alumNombres.add(nomalum);
        }
        for (int i = 0; i < alumNombres.size(); i++) {
            System.out.println(alumNombres.get(i));
        }
    }
    public static void insertarNotas(){}
    public static void insetarAsignaturas(){}
}

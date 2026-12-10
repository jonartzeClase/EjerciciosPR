import java.util.Scanner;

public class EJ8 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Cuantos alumnos tiene la clase?");
        int alumnos= sc.nextInt();
        System.out.println("Cuantas asignaturas hay?");
        int numasignaturas= sc.nextInt();
        int[] notas= new int[alumnos];
        int[] asignaturas= new int[numasignaturas];
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < asignaturas.length; j++) {
                System.out.println("Asignatura: "+j+" dime su nota.");
                int respuestanotas= sc.nextInt();
            }
        }
    }
}

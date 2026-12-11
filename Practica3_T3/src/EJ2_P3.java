import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class EJ2_P3 {
    static Scanner sc= new Scanner(System.in);
    static Deque<String> pilaLibros= new ArrayDeque<>();
    public static void main(String[] args) {
        mostrarMenu();
    }
    public static void mostrarMenu(){
        boolean salir= false;
        do {
            System.out.println("=== Bienvenido al menu ===");
            System.out.println("Elige mediante el numero una opcion.");
            System.out.println("""
                    1: Añadir libro a la pila.
                    2: Consultar el libro en la parte superior.
                    3: Retirar el libro en la parte superior.
                    4: Mostrar todos los libros en la pila.
                    5: Verificar si la pila esta vacia.
                    6: Salir del menu.
                    """);
            int opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1 -> añadirLibro();
                case 2 -> consultarLibroSuperior();
                case 3 -> retirarLibroSuperior();
                case 4 -> mostrarTodosLibros();
                case 5 -> verificarPilaVacia();
                case 6 -> {
                    System.out.println("\n\nGracias por venir.");
                    salir= true;
                }
                default-> System.out.println("Escoge una opcion");
            }
        }while(!salir);
    }
    public static void añadirLibro(){}
    public static void consultarLibroSuperior(){}
    public static void retirarLibroSuperior(){}
    public static void mostrarTodosLibros(){}
    public static void verificarPilaVacia(){}

}

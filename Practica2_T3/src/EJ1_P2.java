import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;



    public class EJ1_P2 {
        public static ArrayList<Double> listaNumeros = new ArrayList<>();
        public static Scanner sc= new Scanner(System.in);
        public static void main(String[] args) {

            boolean salir=false;
            do {
                System.out.println("Introduce numeros reales porfavor.");
                double insertanumeros = sc.nextDouble();
                sc.nextLine();
                System.out.println("Quieres continuar?");
                String continuar= sc.nextLine();
                if (continuar.equalsIgnoreCase("si")){
                    System.out.println("\n Continuemos.");
                    salir=false;
                }else if (continuar.equalsIgnoreCase("no")){
                    System.out.println("Gracias por usar esta app.");
                    salir=true;
                }else{
                    System.out.println("Escribe si para salir, gracias.");
                }
                listaNumeros.add(insertanumeros);
            }while(!salir);
            System.out.println("\n\n==== Bienvenido al menu ====\n" +
                    "a) Visualizar el valor maximo y minimo\n" +
                    "b) Solicitar numero y buscar\n" +
                    "c) Solicitar numero, buscarlo y borrarlo\n" +
                    "d) Convertir arraylist en array\n" +
                    "e) Mostrar elementos\n" +
                    "f) Insertar nuevo elemento al final\n" +
                    "g) Insertar nuevo elemento en posicion indicada\n" +
                    "h) Borrar elemento de posicion concreta\n" +
                    "i) Calcular suma y media de valores\n" +
                    "j) Finalizar");
            String opcion= sc.nextLine();

            switch (opcion){
                case "a" -> valorMaxMin();
                case "b" -> solicitarNumBuscar();
                case "c" -> solicitarNumBuscarBorrar();
                case "d" -> convertirEnArray();
                case "e" -> mostrarNumElement();
                case "f" -> insertarNuevoElement();
                case "g" -> insertarNuevoElementPosic();
                case "h" -> borrarElement();
                case "i" -> calcularSumaMedia();
                case "j" -> System.out.println("Gracias por venir.");

            }



            for (int i = 0; i < listaNumeros.size(); i++) {
                System.out.println(listaNumeros.get(i));
            }

        }
        public static void valorMaxMin(){
            double notamax= Collections.max(listaNumeros);
            double notamin= Collections.min(listaNumeros);
            System.out.println("La nota mas alta es: "+notamax+"\n" +
                    "La nota mas baja es: "+notamin);
        }
        public static void solicitarNumBuscar(){
            System.out.println("Que numero quieres buscar?");
            double buscarnum= sc.nextDouble();
        }
        public static void solicitarNumBuscarBorrar(){}
        public static void convertirEnArray(){}
        public static void mostrarNumElement(){}
        public static void insertarNuevoElement(){}
        public static void insertarNuevoElementPosic(){}
        public static void borrarElement(){}
        public static void calcularSumaMedia(){}


    }
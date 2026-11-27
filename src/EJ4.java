import java.util.Scanner;

public class EJ4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String[] meses= {"Enero","Febrero","Marzo","Abril","Mayo","Junio","Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};
        System.out.println("Porfavor introduce un mes: \n" +
                "(En letras porfavor.)");
        String mes= sc.nextLine();
        boolean bien= false;
        for (int i = 0; i < meses.length && bien== true; i++) {
            if (mes.equalsIgnoreCase(meses[i])) {
                bien=true;
            }
            if (bien== true){
                System.out.println("Correcto!");
            }else{
            System.out.println("Esta mal, incorrecto!!!!");
            }
        }
    }
 }


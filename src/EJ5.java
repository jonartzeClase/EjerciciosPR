import java.util.Scanner;

public class EJ5 {
    public static Scanner sc= new Scanner(System.in);
    static char Letras[]= {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','Ñ','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
    public static void main(String[] args) {
        System.out.println("Escribe una frase: ");
        String frase= sc.nextLine().toUpperCase();
        StringBuilder sb= new StringBuilder();
        for (int j = 0; j < Letras.length; j++){
            int contador = 0;
            for (int i = 0; i < frase.length(); i++) {
                if (frase.charAt(i) == Letras[j]){
                    contador++;
                }
            }
            sb.append(Letras[j]+": "+contador+"\n");
        }
        System.out.println(sb);

    }
}

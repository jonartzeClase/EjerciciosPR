import javax.swing.*;
import java.util.Arrays;
import java.util.Scanner;

public class EJ6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] codProductos = {10, 23, 30, 47, 55, 65, 135, 256, 526, 663};
        int[] productos = new int[10];
        int respuesta;
        do {
            System.out.println("Va a realizar una compra?");
            System.out.println("Indique con el id del producto: ");
            int codrespuesta = sc.nextInt();
            int posicion = Arrays.binarySearch(codProductos, codrespuesta);
            if (posicion >= 0) {
                System.out.println("Indica la cantidad vendida: ");
                int vendidas = sc.nextInt();
                productos[posicion] = productos[posicion] + vendidas;
            } else {
                System.out.println("ERROR: El codigo introducido no es valido.");
            }
            respuesta = JOptionPane.showConfirmDialog(null, "¿Quieres registrar otra venta?", "Ventas", JOptionPane.YES_NO_OPTION
            );
        }while (respuesta== JOptionPane.YES_OPTION);
        for (int i = 0; i < productos.length - 1; i++) {
            for (int j = i + 1; j < productos.length; j++) {
                if (productos[i] > productos[j]){
                    int auxproductos = productos[i];
                    productos[i]= productos[j];
                    productos[j]= auxproductos;

                    int auxcodproductoss= codProductos[i];
                    codProductos[i]= codProductos[j];
                    codProductos[j]= auxcodproductoss;
                }
            }
        }
        String mensaje= "Resumen de ventas de menos a mayor: \n";
        for (int i = 0; i < codProductos.length; i++) {
            mensaje += "Codigo: "+ codProductos[i] + " - Unidades vendidas: "+ productos[i]+ "\n";
        }
        JOptionPane.showMessageDialog(null, mensaje);
    }
}

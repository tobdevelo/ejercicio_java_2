package t3;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("Crearemos coches");
        System.out.println("Ingrese la marca del coche");
        Scanner scanner = new Scanner(System.in);
        String marca = scanner.nextLine();
        System.out.println("Ingrese el modelo del coche");
        String modelo = scanner.nextLine(); 
        scanner.close();
        Coche coche1 = new Coche(marca, modelo);

        Coche.contadorCoches();
    }
}

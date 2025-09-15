package t4;
import java.util.Scanner;
public class Prueba { public static void main(String[] args) {
    Coche coche1 = new Coche();
    Scanner scanner = new Scanner(System.in);

    System.out.println("ingrese la marca del coche");
    String marca = scanner.nextLine();
    coche1.setMarca(marca); 
    System.out.println("ingrese el modelo del coche");
    String modelo = scanner.nextLine(); 
    coche1.setModelo(modelo);
    System.out.println("ingrese la valocidad de aceleracion del coche");
    double velocidad = scanner.nextDouble();
    coche1.acelerar(velocidad);
    scanner.close();

    coche1.mostrarDatos();
    

}
    
}

package t3;
import java.util.Scanner;
public class Prueba {
    public static void main(String[] args) {
        System.out.println("digite dos numeros para realizar operaciones matematicas");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();  
        int b = scanner.nextInt();
        scanner.close();    

        System.out.println("Suma: " + Matematicas.sumar(a, b));
        System.out.println("Resta: " + Matematicas.restar(a, b));
        System.out.println("Multiplicación: " + Matematicas.multiplicar(a, b));
        System.out.println("División: " + Matematicas.dividir(a, b));

        System.out.println("Mostrar numeros: " + Matematicas.mostrarNumeros(a, b));
    }
     
}

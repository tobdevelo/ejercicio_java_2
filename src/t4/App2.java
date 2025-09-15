package t4;
import java.util.Scanner;
public class App2 {

    public static void main(String[] args) {
       Estudiante estudiante1 = new Estudiante();
         Scanner scanner = new Scanner(System.in);
System.out.println("ingrese el nombre del estudiante");
String nombre = scanner.nextLine();
estudiante1.setNombre(nombre);
System.out.println("ingrese la edad del estudiante");
int edad = scanner.nextInt();
estudiante1.setEdad(edad);
System.out.println("ingrese la nota promedio del estudiante");
double notaPromedio = scanner.nextDouble();
estudiante1.setNotaPromedio(notaPromedio);
scanner.close();

       System.out.println("Nombre: " + estudiante1.getNombre());
         System.out.println("Edad: " + estudiante1.getEdad());
            System.out.println("Nota Promedio: " + estudiante1.getNotaPromedio());
    }
}

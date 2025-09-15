package t3;

public class Matematicas {

    private int a;
    private int b;

    public Matematicas() {
        this.a = 0;
        this.b = 0;
    }
    public Matematicas(int a, int b) {
        this.a = a;
        this.b = b;
    }


    public static int sumar(int a, int b) {
        return a + b;
    }   
    public static int restar(int a, int b) {
        return a - b;
    }   
    public static int multiplicar(int a, int b) {
        return a * b;
    }   
    public static int dividir(int a, int b) {
        if (b == 0) {
            System.out.println("No se puede dividir por cero");
            return 0;
        }
        return a / b;
    }
    
    public static void mostrarNumeros(int a, int b) {
        System.out.println(this.a + this.b);
           }
}

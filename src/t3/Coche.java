package t3;
public class Coche {
    private String marca;
    private String modelo;
    public static int contadorGlobalCoches = 0   ;

    public Coche() {
        this.marca = "Sin marca";
        this.modelo = "Sin modelo";
        
    }
    
    public Coche(String marca, String modelo) {
      this.marca = marca;
      this.modelo = modelo; 
      Coche.contadorGlobalCoches++;
    }

    public static void contadorCoches() {
        System.out.println("el total de coches es: " + contadorGlobalCoches);
    }   


}

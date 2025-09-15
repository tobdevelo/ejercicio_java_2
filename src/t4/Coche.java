package t4;

public class Coche {
    private String marca;
    private String modelo;
    private double velocidadMaxima;  ;

    public Coche() {
        this.marca = "Sin marca";
        this.modelo = "Sin modelo";
        this.velocidadMaxima = 60;
    }
    
    public Coche(String marca, String modelo, double velocidadMaxima) {
      this.marca = marca;
      this.modelo = modelo; 
      this.velocidadMaxima = velocidadMaxima;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getMarca() {
        return marca;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getModelo() {
        return modelo;
    }
    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }
  
    public void acelerar(double incremento) {
        if (incremento > 0) {
            this.velocidadMaxima += incremento;
            System.out.println("aumentamo en la velocidad en: " + incremento + " km/h, la nueva velocidad maxima es: " + this.velocidadMaxima + " km/h  ");
        } else{
            System.out.println("El incremento debe ser positivo");
        }
    }
    public void mostrarDatos() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Velocidad Máxima: " + velocidadMaxima + " km/h");
    }
}

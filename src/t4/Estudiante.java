package t4;

public class Estudiante {
    private String nombre;
    private int edad;
    private double notaPromedio;

    public Estudiante() {
        this.nombre = "Sin nombre";
        this.edad = 0;
        this.notaPromedio = 0.0;
    }   
    public Estudiante(String nombre, int edad, double notaPromedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.notaPromedio = notaPromedio;
    }
    public String getNombre() {
            return nombre;
        }
        
     
    public void setNombre(String nombre) {
        if(nombre != null && !nombre.trim().isEmpty()) {
        this.nombre = nombre;
        } else {
            System.out.println("El nombre no puede estar vacío");
        }
    }       
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        if(edad >= 0){
            this.edad = edad;
        }else{
            System.out.println("La edad no puede ser negativa");
        }
      }
    public double getNotaPromedio() {
        return notaPromedio;
    }
    public void setNotaPromedio(double notaPromedio) {
        if (notaPromedio >= 0.0 && notaPromedio <= 5.0) {
            this.notaPromedio = notaPromedio;
        } else {
            System.out.println("La nota promedio debe estar entre 0.0 y 5");
        }
        
    }

}


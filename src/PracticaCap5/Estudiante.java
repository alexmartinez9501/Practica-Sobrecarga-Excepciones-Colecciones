package PracticaCap5;

public class Estudiante {
    private String nombre;
    private int edad;




    public Estudiante(String nombre,int edad){
        if (edad <=0){
            throw new IllegalArgumentException("La edad debe ser mayor que cero");

        }
        this.nombre = nombre;
        this.edad = edad;
    }
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
}

package PracticaCap5;


    import java.util.ArrayList;

    public class Main {

        // Sobrecarga de métodos
        public static void mostrarEstudiante(String nombre) {
            System.out.println("Nombre: " + nombre);
        }

        public static void mostrarEstudiante(String nombre, int edad) {
            System.out.println("Nombre: " + nombre + " Edad: " + edad);
        }

        public static void main(String[] args) {

            ArrayList<Estudiante> estudiantes = new ArrayList<>();

            try {
                estudiantes.add(new Estudiante("Alexander", 22));
                estudiantes.add(new Estudiante("Luis", 20));

                // Genera error
                estudiantes.add(new Estudiante("Pedro", -5));

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            for (Estudiante e : estudiantes) {
                mostrarEstudiante(e.getNombre(), e.getEdad());
            }
        }
    }


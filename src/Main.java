
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        // Uso de objeto Scanner
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce el nombre: ");
        String nombre = lector.nextLine();
        System.out.println("Introduce el DNI: ");
        String dni = lector.nextLine();
        System.out.println("Introduce tu edad: ");
        int edad = lector.nextInt();

        Persona persona = new Persona (edad, dni, nombre, null, ""); //null y "" es cadena vacia. los dos lo mismo
        System.out.println("Datos introducidos correctamente: " + persona.toString());
        //Cierre del scaner
        lector.close();
    }
}

import java.util.Scanner; 

/**
 *
 * @author jessi
 */
public class verificaredad {
    

    public static boolean puedeVotar(int edad) {
        return edad >= 18;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = entrada.nextInt();

        boolean resultado = puedeVotar(edad);

        if (resultado) {
            System.out.println("Puede votar.");
        } else {
            System.out.println("No puede votar.");
        }

        entrada.close();
    }
}

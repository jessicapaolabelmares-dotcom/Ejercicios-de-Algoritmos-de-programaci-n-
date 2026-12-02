import java.util.Scanner;

/**
 *
 * @author jessi
 */
public class palindromo {

    public static boolean esPalindromo(String texto) {
        String invertido = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido += texto.charAt(i);
        }

        return texto.equalsIgnoreCase(invertido);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese una cadena de texto: ");
        String texto = entrada.nextLine();

        if (esPalindromo(texto)) {
            System.out.println("Es un palíndromo");
        } else {
            System.out.println("No es palíndromo");
        }

        entrada.close();
    }
}

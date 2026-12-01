

import java.util.Scanner; 
/**
 *
 * @author jessi
 */
public class manipulaciontexto {
    

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese un texto:");
        String texto = sc.nextLine();

        texto = texto.toLowerCase();

        String[] palabras = texto.split("\\s+");
        int contador = 0;

        for (String palabra : palabras) {
            if (palabra.equals("ingeniería")) {
                contador++;
            }
        }

        System.out.println("La palabra 'ingeniería' aparece " + contador + " veces.");

        sc.close();
    }
}

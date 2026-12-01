
    import java.util.Scanner; 
/**
 *
 * @author jessi
 */
public class Convertirnombres {
    

    public static String convertirMayusculas(String nombre) {
        return nombre.toUpperCase();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String nombre;

        while (true) {

            System.out.print("Ingrese un nombre completo (o escriba 'salir' para terminar): ");
            nombre = sc.nextLine();

            if (nombre.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }

            System.out.println("Nombre en mayúsculas: " + convertirMayusculas(nombre));
            System.out.println();
        }

        sc.close();
    }
}

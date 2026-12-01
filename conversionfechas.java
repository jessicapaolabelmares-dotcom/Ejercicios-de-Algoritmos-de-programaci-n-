
import java.time.LocalDate; 
import java.util.Scanner;

/**
 *
 * @author jessi
 */
public class conversionfechas {
    
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una fecha (YYYY-MM-DD): ");
        String fechaTexto = sc.nextLine();

        LocalDate fecha = LocalDate.parse(fechaTexto);

        LocalDate semanaDespues = fecha.plusWeeks(1);

        LocalDate mesAntes = fecha.minusMonths(1);

        System.out.println("\nFecha ingresada: " + fecha);
        System.out.println("Una semana después: " + semanaDespues);
        System.out.println("Un mes antes: " + mesAntes);

        sc.close();
    }
}

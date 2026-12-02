import java.util.Scanner; 

/**
 *
 * @author jessi
 */
public class areayperimetrodeuncirculo {
    
    public static double calcularArea(double radio) {
        return Math.PI * Math.pow(radio, 2);
    }

    public static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el radio del círculo: ");
        double radio = entrada.nextDouble();

        double area = calcularArea(radio);
        double perimetro = calcularPerimetro(radio);

        System.out.println("\nResultados:");
        System.out.println("Área del círculo: " + area);
        System.out.println("Perímetro del círculo: " + perimetro);

        entrada.close();
    }
}

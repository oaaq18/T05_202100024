
package practicas._t05;
import java.util.Scanner;
/**
 *
 * @author alejandro
 */
public class App {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int opcion;
        
        do {
            int a=0;
            int b=0;
            int resultado=0;
            System.out.println("------MENU------");
            System.out.println("1.division con try-catch ");
            System.out.println("2.division sin try-catch ");
            System.out.println("3.Salir");
            System.out.print("seleccione una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    try {
                        System.out.print("ingrese el numero a dividir: ");
                         a = sc.nextInt();

                        System.out.print("ingrese el numero por el que se va dividir: ");
                        b = sc.nextInt();
                        resultado = a / b; 
                     System.out.println("resultado: " + resultado);            
                     } catch (ArithmeticException e) {
                        System.out.println("ERROR: No se puede dividir entre cero.");
                    } catch (Exception e) {
                     System.out.println("Error: Entrada no válida.");
                    }

                    break;

                case 2:
                    
                     System.out.print("ingrese el numero a dividir: ");
                     a = sc.nextInt();

                    System.out.print("ingrese el numero por el que se va dividir: ");
                    b = sc.nextInt();

                    resultado = a / b;  
                    break;

                case 3:
                    System.out.println("saliendo...");
                    break;

                default:
                    System.out.println("opcion inválida");
            }

        } while (opcion != 3);
    }
}

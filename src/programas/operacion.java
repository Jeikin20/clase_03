
package programas;
import java.util.Scanner;

public class operacion {
    public static void main(String[] args) {
        double n1, n2, suma, promedio;
        Scanner lectura = new Scanner(System.in);
        
        System.out.print("Ingrese numero 1: ");
        n1=lectura.nextDouble();
        
        System.out.print("Ingrese numero 2: ");
        n2=lectura.nextDouble();
        
        //operaciones
        suma= n1+n2;
        promedio=suma/2;
        //prueba de cambio
        
        System.out.println("La suma de ambos numeros es: "+suma);
        System.out.println("El promedio es: "+promedio);
    }
}

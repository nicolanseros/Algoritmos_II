// Programa que tiene dos numeros y realiza distintos calculos
package ejercicio_10;
import java.util.Scanner;
public class Calculos {
    
	
	public static void main(String[] args) {
		Scanner lectura = new Scanner(System.in);
		System.out.print("Ingrese un numero: ");
	    int numero_1 = lectura.nextInt();
	    System.out.print("\nIngrese otro numero: ");
	    int numero_2 = lectura.nextInt();
	    lectura.close();
	    int suma = sumar(numero_1, numero_2);
	    System.out.println("\nLa suma de los numeros es: " + suma);
	    int resta = restar(numero_1,numero_2);
	    System.out.println("La resta de los numeroes es: " + resta);
	    int multiplicacion = multiplicar(numero_1,numero_2);
	    System.out.println("La multiplicacion de los numeros es: " + multiplicacion);
	    int division = dividir(numero_1,numero_2);
	    System.out.println("La division de los numeros es:" + division);
	    }
	public static int dividir(int num1,int num2) {
		return num1 / num2;
	}
	public static int multiplicar(int num1,int num2) {
		return num1 * num2;
	}
	    
	public static int sumar(int num1,int num2) {
		return num1 + num2;
		
	}
	public static int restar(int num1, int num2){
		return num1 - num2;
	}

}

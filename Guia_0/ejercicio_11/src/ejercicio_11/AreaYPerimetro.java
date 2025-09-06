package ejercicio_11;
import java.util.Scanner;

public class AreaYPerimetro {
	public static void main(String[] args) {
		Scanner lectura = new Scanner(System.in);
		System.out.print("Escriba (en cm) la longitud de la base del rectángulo: ");
		int base = lectura.nextInt();
		System.out.print("\nEscriba (en cm) la longitud de la altura del rectángulo: ");
		int altura = lectura.nextInt();
		int perimetro = calcularperimetro(base, altura);
		System.out.println("\nEl perimetro del rectangulo es: " + perimetro);
		int area = calculararea(base,altura);
		System.out.println("El area del perimetro es:" + area);
	}
    public static int calcularperimetro(int b, int alt) {
    	return b*2 + alt*2;
    }
    public static int calculararea(int b, int alt) {
    	return b*alt;
    }
}

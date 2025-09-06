package ejercicio_12;
import java.util.Scanner;
public class PerimetroYAreaCirculo {
       public static void main(String[] args) {
    	   Scanner lectura = new Scanner(System.in);
    	   System.out.print("Escriba (en cm) el radio del circulo del que quiere calcular perimetro y area: ");
    	   float radio = lectura.nextFloat();
    	   lectura.close();
    	   float area_circulo = CalculoArea(radio);
    	   System.out.println("El area del circulo es:" + area_circulo);
    	   float perimetro_circulo = CalculoPerimetro(radio);
    	   System.out.println("El perimetro del circulo es:" + perimetro_circulo);
       }
           public static float CalculoPerimetro(float r) {
        	   float pi = 3.14f;
        	   return pi * r * 2;
           }
           public static float CalculoArea(float r) {
        	   float pi = 3.14f;
        	   return pi * r * r;
           }
}

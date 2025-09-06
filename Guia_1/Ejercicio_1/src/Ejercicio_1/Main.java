package Ejercicio_1;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Integer nota_alumno;
		System.out.print("Escriba la nota que se sacó:  ");
        nota_alumno = entrada.nextInt();
        Nota alumno = new Nota(nota_alumno);
        System.out.println("\nUsted se sacó la siguiente nota: " + alumno.obtenerValor());
        if (alumno.aprobado()) {
        	System.out.println("El alumno aprobó");
        } else {
        	System.out.println("El alumno desaprobó");
        }
        int quiere_modificar;
        System.out.println("Escriba 1 si quiere modificar la nota, o 0 si la quiere dejar tal como está");
        quiere_modificar = entrada.nextInt();
        if (quiere_modificar == 1) {
        	Integer nueva_nota;
        	System.out.println("Escriba su nueva nota: ");
        	nueva_nota = entrada.nextInt();
        	alumno.recuperar(nueva_nota);
        	System.out.println("Su nueva nota es: " + alumno.obtenerValor());
        }
	}

}

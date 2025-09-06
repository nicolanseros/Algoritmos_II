package ejercicio_integrador_objetos;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		String nombre,materia;
		int legajo,parcial,tp;
		System.out.println("Esrciba el nombre del alumno: ");
		nombre = entrada.nextLine();
		System.out.println("Escriba el legajo del alumno: ");
		legajo = entrada.nextInt();
		entrada.nextLine();
        System.out.println("Escriba la materia que desea cargar: ");
        materia = entrada.nextLine();
        System.out.println("Escriba la nota del tp: ");
        tp = entrada.nextInt();
        System.out.println("Escriba la nota del parcial: ");
        parcial = entrada.nextInt();
        Alumno alumno_1 = new Alumno(nombre,legajo,materia,parcial,tp);
        alumno_1.MostrarDatos();
        int respuesta;
        System.out.println("Desea saber si el alumno está aprobado? Escriba 1 si quiere saber, 0 si no");
        respuesta = entrada.nextInt();
        entrada.nextLine();
        entrada.close();
        if (respuesta == 1) {
        	alumno_1.ImprimirAprobacion();
        }
        System.out.println("Finalizando el programa");
       
	}

}

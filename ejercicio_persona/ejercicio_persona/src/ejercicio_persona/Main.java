package ejercicio_persona;

import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Ingrese su nombre: ");
		String nombre = entrada.nextLine();
		System.out.print("\nIngrese su edad: ");
		int edad = entrada.nextInt();
		Persona persona_1 = new Persona(nombre,edad);
		entrada.close();
		persona_1.MostrarDatos();
		

	}

}

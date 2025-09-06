package ejercicio_integrador_objetos;

public class Alumno {
	private String nombre_completo;
	private int legajo;
	String materia;
	private Notas notas;
	public Alumno(String nombre,int legajo,String materia,int nota_parcial, int nota_tp) {
		this.nombre_completo = nombre;
		this.materia = materia;
		this.legajo = legajo;
		this.notas = new Notas(nota_parcial, nota_tp);
		
	}
	public void MostrarDatos() {
		System.out.println("Nombre: " + nombre_completo);
		System.out.println("Legajo: " + legajo);
		System.out.println("Materia: " + materia);
		notas.MostrarNotas();
	}
	public void ImprimirAprobacion() {
		boolean aprobado = notas.EstaAprobado();
		if (aprobado == true) {
			System.out.println("El alumno está aprobado");
		} else {
			System.out.println("El alumno no está aprobado");
		}
	}
		
		
}



package ejercicio_persona;

public class Persona {
	private String nombre;
	private Integer edad;
	
	/**
	 * 
	 * @param nombre es el nombre de la persona 
	 * @param edad   es la edad de la persona 
	 */
	
	public Persona(String nombre,Integer edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	public void MostrarDatos() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Edad: " + edad );
	}

}

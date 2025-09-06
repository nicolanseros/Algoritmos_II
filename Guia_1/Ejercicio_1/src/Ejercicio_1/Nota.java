package Ejercicio_1;

public class Nota {
	/* pre: valor esta comprendido entre 1 y 10
	 * post: inicializa la Nota con el valor indicado
	 */
	Integer nota;
   public Nota(Integer valor) {
	   this.nota = valor;
   }
   /*
    post: devuelve el valor numérico de la Nota
    */
   public int obtenerValor() {
	   return nota;
   }
   /*
    post: indica si la Nota permite o no la aprobacion
    */
   public boolean aprobado(){
	   if (nota >= 4) {
		   return true;
	   }
	   return false;
   }
   public boolean desaprobado() {
	   if (nota <= 4) {
		   return true;
	   }
	   return false;
   }
   public void recuperar(Integer NuevoValor) {
	   if (NuevoValor >= this.nota){
		   this.nota = NuevoValor;
	   }
	  
   }
}


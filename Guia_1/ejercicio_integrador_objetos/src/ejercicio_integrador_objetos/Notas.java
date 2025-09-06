package ejercicio_integrador_objetos;

public class Notas {
       private int nota_parcial;
       private int nota_tp;
       
       public Notas(int nota_parcial,int nota_tp) {
    	   this.nota_parcial = nota_parcial;
    	   this.nota_tp = nota_tp;
    	}
       
       public void MostrarNotas() {
    	   System.out.println("Nota parcial: " + nota_parcial);
    	   System.out.println("Nota tp:" + nota_tp);
       }
       public boolean EstaAprobado() {
    	   if(nota_parcial >=4  && nota_tp >=4) {
    		   return true;
    	   }
           return false;
       }
       
}

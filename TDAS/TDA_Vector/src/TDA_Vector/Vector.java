package TDA_Vector;

public class Vector {
      int[]elementos;
      int cantidad_elementos;
      
      public Vector(int longitud) {
    	  elementos = new int[longitud];
    	  cantidad_elementos = 0;
    	  
      }
      public int[] redimensionar() {
    	  if(cantidad_elementos == elementos.length ) {
    		 int nueva_longitud = elementos.length + 1;
    		 Vector nuevo_vector = new Vector(nueva_longitud);
    		 for (int i = 0; i <= nuevo_vector.elementos[i];i++) {
    			 
    		 }
    	  }
      }
}

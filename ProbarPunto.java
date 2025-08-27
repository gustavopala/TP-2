/**
 * La clase ProbarPunto contiene el método main para probar la clase {@link Punto}.
 * 
 * Se crean instancias de puntos, se muestran sus coordenadas iniciales,
 * se desplazan y se muestran nuevamente para verificar que los métodos
 * de la clase Punto funcionan correctamente.
 * 
 * 
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class ProbarPunto{
  public static void main(String [] args){
    // Crear punto con coordenadas en (0,0)
    Punto punto1 = new Punto();
    // Crear puntos con coordenadas iniciales
    Punto punto2 = new Punto(7.5, 0.5);
    // Mostrar coordenadas iniciales
    System.out.println("Coordenadas: "+ punto1.coordenadas());
    // Desplazar punto1 y mostrarlo
    punto1.desplazar(3, 4);
    punto1.mostrar();
    // Mostrar punto2 sin desplazamiento
    punto2.mostrar();
  }
}
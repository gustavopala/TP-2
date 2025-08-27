/**
 * La clase Punto representa un punto en el plano cartesiano
 * con coordenadas {@code x} e {@code y}.
 * 
 * Permite crear puntos, desplazarlos, mostrar sus coordenadas
 * y obtenerlas como un String formateado.
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class Punto{
  private double x;
  private double y;
  
  /**
   * Constructor por defecto que crea un punto en el origen (0,0).
   */
  public Punto(){
    setX(0);
    setY(0);
  }
  
  /**
   * Constructor que crea un punto con coordenadas especificadas.
   * 
   * @param p_x coordenada X del punto
   * @param p_y coordenada Y del punto
   */
  public Punto(double p_x, double p_y){
    setX(p_x);
    setY(p_y);
  }
  
  public double getX(){ return x; }
  
  public double getY(){ return y; }
  
  private void setX( double p_x ) { x = p_x; }
  
  private void setY( double p_y ) { y = p_y; }
  
  /**
   * Desplaza el punto sumando los valores indicados a las coordenadas.
   * 
   * @param p_dx desplazamiento en X
   * @param p_dy desplazamiento en Y
   */
  public void desplazar (double p_dx, double p_dy){
    setX(getX() + p_dx);
    setY(getY() + p_dy);
  }
  
  /**
   * Muestra en consola las coordenadas del punto.
   */
  public void mostrar (){
    System.out.println("Punto. X: " + getX() +", Y: " + getY());
  }
  
  /**
   * Devuelve las coordenadas del punto como un String formateado "(x, y)".
   * 
   * @return String con las coordenadas
   */
  public String coordenadas (){
    return "("+getX() +", " + getY()+")";
  }
}
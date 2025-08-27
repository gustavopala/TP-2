/**
 * La clase ProbarEmpleado contiene el método main para probar la clase {@link Empleado}.
 * 
 * Se crea un objeto de tipo Empleado, se muestra su información en línea y
 * también se imprime de forma detallada mediante el método {@link Empleado#mostrar()}.
 * 
 * Esta clase sirve como programa de prueba (driver) para verificar el funcionamiento
 * de la clase Empleado.
 * 
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class ProbarEmpleado{
  public static void main(String [] args){
    // Crear un empleado con datos iniciales
    Empleado empleado1 = new Empleado(2035123438, "Perez", "Juan", 15000, 2003);
    // Mostrar información resumida en línea
    System.out.println(empleado1.mostrarLinea());
    // Mostrar información completa
    empleado1.mostrar();
  }
}
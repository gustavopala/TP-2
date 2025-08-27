/**
 * La clase ProbarLaboratorio contiene el método main que se utiliza
 * para probar el funcionamiento de la clase {@link Laboratorio}.
 * 
 * Crea dos laboratorios de ejemplo (uno con compra mínima y día de entrega
 * y otro sin esos datos) y luego modifica algunos valores para mostrar
 * los resultados en consola.
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class ProbarLaboratorio{
  /**
   * Método principal que ejecuta las pruebas de la clase {@link Laboratorio}.
   * 
   * @param args Argumentos de línea de comandos (no utilizados en este programa).
   */
  public static void main(String [] args){
    // Laboratorio sin compra mínima ni día de entrega
    Laboratorio laboratorio1 = new Laboratorio("Colgate S.A.", "Junín 5204", "54-11-4239-8447");
    // Laboratorio con compra mínima y día de entrega definidos
    Laboratorio laboratorio2 = new Laboratorio("Colgate S.A.", "Junín 5204", "54-11-4239-8447", 5000, 22);
    // Modificación de valores en laboratorio1
    laboratorio1.nuevaCompraMinima(10000);
    laboratorio1.nuevoDiaEntrega(29);
    // Mostrar información de ambos laboratorios
    System.out.println(laboratorio1.mostrar());
    System.out.println(laboratorio2.mostrar());
  }
}
/**
 * La clase CrearPersona contiene el método main para ejecutar 
 * un programa de prueba que instancia un objeto de la clase {@link Persona}
 * y muestra su información en consola.
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class CrearPersona {

  /**
  * Método principal que crea una persona de ejemplo, testea metodos e imprime
  * sus datos utilizando el método {@link Persona#mostrar()}.
  *
  * @param args Argumentos de línea de comandos (no utilizados en este ejemplo).
  */
  public static void main(String[] args) {
    Persona persona = new Persona(39616132, "Gustavo", "Palavecino", 1996);
    persona.mostrar();
    System.out.println ("Prueba metodo apeYNom: " + persona.apeYNom());
  }
}
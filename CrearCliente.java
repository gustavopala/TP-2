/**
 * La clase CrearCliente contiene el método main que se utiliza
 * para probar el funcionamiento de la clase {@link Cliente}.
 * 
 * Crea un cliente de ejemplo, muestra su información, modifica su saldo 
 * utilizando diferentes métodos y finalmente prueba el método {@link Cliente#apeYnom()}.
 * 
 * Sirve como clase de prueba (driver) para verificar que la clase Cliente 
 * funciona correctamente.
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class CrearCliente{
  public static void main(String [] args){
    // Crear un cliente con datos iniciales
    Cliente cliente1 = new Cliente(24444333, "Perez", "Juan", 200.00);
    cliente1.mostrar();
    // Incrementar saldo en $100
    cliente1.agregaSaldo(100);
    cliente1.mostrar();
    // Asignar un nuevo saldo fijo
    cliente1.nuevoSaldo(500);
    cliente1.mostrar();
    // Probar método de presentación de apellido y nombre
    System.out.println("Testeando metodo apeYnom: " + cliente1.apeYnom());
  }
}
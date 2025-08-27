/**
 * La clase Cliente representa un cliente de un sistema bancario o comercial,
 * con atributos básicos como DNI, nombre, apellido y saldo disponible.
 * 
 * Proporciona métodos para consultar y modificar el saldo, así como
 * mostrar la información del cliente en consola.
 * 
 * También incluye utilidades para obtener el nombre y apellido en
 * diferentes formatos.
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class Cliente {
  private int nroDNI;
  private String apellido;
  private String nombre;
  private double saldo;

  /**
   * Constructor de la clase Cliente.
   * 
   * @param p_dni DNI del cliente
   * @param p_apellido Apellido del cliente
   * @param p_nombre Nombre del cliente
   * @param p_importe Saldo inicial del cliente
   */
  Cliente(int p_dni, String p_apellido, String p_nombre, double p_importe){
    setDni(p_dni);
    setApellido(p_apellido);
    setNombre(p_nombre);
    setSaldo(p_importe);
  }

  private void setDni(int p_dni){ nroDNI = p_dni; }

  private void setApellido(String p_apellido){ apellido = p_apellido; }

  private void setNombre(String p_nombre){ nombre = p_nombre; }

  private void setSaldo(double p_importe){ saldo = p_importe; }

  public int getDni(){ return nroDNI; }

  public String getApellido(){ return apellido; }

  public String getNombre(){ return nombre; }

  public double getSaldo(){ return saldo; }

  /**
   * Muestra en consola los datos principales del cliente:
   * nombre, apellido, DNI y saldo.
   */
  public void mostrar(){
    System.out.println("-Cliente-");
    System.out.println("Nombre y Apellido: " + nomYape() + " (" + getDni() + ")");
    System.out.println("Saldo: $" + getSaldo());
  }

  /**
   * Actualiza el saldo del cliente.
   * 
   * @param p_importe nuevo saldo
   * @return el saldo actualizado
   */
  public double nuevoSaldo(double p_importe){
    setSaldo(p_importe);
    return getSaldo();
  }

  /**
   * Incrementa el saldo del cliente en un importe determinado.
   * 
   * @param p_importe importe a sumar
   * @return el saldo actualizado
   */
  public double agregaSaldo(double p_importe){
    setSaldo(getSaldo() + p_importe);
    return getSaldo();
  }

  /**
   * Devuelve el nombre completo en formato "Apellido Nombre".
   * 
   * @return String con "Apellido Nombre"
   */
  public String apeYnom(){
    return getApellido() + " " + getNombre();
  }

  /**
   * Devuelve el nombre completo en formato "Nombre Apellido".
   * 
   * @return String con "Nombre Apellido"
   */
  public String nomYape(){
    return getNombre() + " " + getApellido();
  }
}
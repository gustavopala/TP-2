/**
 * La clase Laboratorio representa un laboratorio con información básica
 * como nombre, domicilio, teléfono, compra mínima y día de entrega.
 * 
 * Ofrece constructores para inicializar un laboratorio con o sin valores
 * de compra mínima y día de entrega, además de métodos para consultar
 * y modificar dichos atributos.
 * 
 * También permite mostrar la información principal del laboratorio
 * en formato de texto.
 * 
 * @author Gustavo Montes Palavecino 
 * @version 1.0.0
 */
public class Laboratorio{
  private String nombre;
  private String domicilio;
  private String telefono;
  private int compraMinima;
  private int diaEntrega;
  
  /**
   * Constructor de la clase Laboratorio con todos los datos.
   * 
   * @param p_nombre nombre del laboratorio
   * @param p_domicilio domicilio del laboratorio
   * @param p_telefono teléfono de contacto
   * @param p_compraMinima compra mínima requerida
   * @param p_diaEntero día de entrega asignado
   */
  Laboratorio(String p_nombre, String p_domicilio, String p_telefono, int p_compraMinima, int p_diaEntero){
    setNombre(p_nombre);
    setDomicilio(p_domicilio);
    setTelefono(p_telefono);
    setCompraMinima(p_compraMinima);
    setDiaEntrega(p_diaEntero);
  }
  
  /**
   * Constructor de la clase Laboratorio sin compra mínima ni día de entrega.
   * 
   * @param p_nombre nombre del laboratorio
   * @param p_domicilio domicilio del laboratorio
   * @param p_telefono teléfono de contacto
   */
  Laboratorio(String p_nombre, String p_domicilio, String p_telefono){
    setNombre(p_nombre);
    setDomicilio(p_domicilio);
    setTelefono(p_telefono);
  }
  
  public String getNombre(){
    return nombre;
  }
  
  public String getDomicilio(){
    return domicilio;
  }
  
  public String getTelefono(){
    return telefono;
  }
  
  public int getCompraMinima(){
    return compraMinima;
  }
  
  public int getDiaEntrega(){
    return diaEntrega;
  }
  
  private void setNombre(String p_nombre){
    nombre = p_nombre;
  }
  
  private void setDomicilio(String p_domicilio){
    domicilio = p_domicilio;
  }
  
  private void setTelefono(String p_telefono){
    telefono = p_telefono;
  }
  
  private void setCompraMinima(int p_compraMinima){
    compraMinima = p_compraMinima;
  }
  
  private void setDiaEntrega(int p_diaEntrega){
    diaEntrega = p_diaEntrega;
  }
  
  /**
   * Cambia la compra mínima del laboratorio.
   * 
   * @param p_compraMinima nueva compra mínima
   */
  public void nuevaCompraMinima(int p_compraMinima){
    setCompraMinima(p_compraMinima);
  }
  
  /**
   * Cambia el día de entrega del laboratorio.
   * 
   * @param p_diaEntrega nuevo día de entrega
   */
  public void nuevoDiaEntrega(int p_diaEntrega){
    setDiaEntrega(p_diaEntrega);
  }
  
  /**
   * Muestra la información principal del laboratorio.
   * 
   * @return un String con nombre, domicilio y teléfono
   */
  public String mostrar(){
    return ("Laboratorio: "+ getNombre()+"\n"+"Domicilio: "+getDomicilio()+" - "+"Telefono: "+ getTelefono());
  }
}
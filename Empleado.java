/**
 * La clase Empleado representa a un empleado con información básica como CUIL, 
 * nombre, apellido, sueldo básico y año de ingreso.
 * 
 * Permite calcular la antigüedad, descuentos, adicionales según antigüedad
 * y sueldo neto, además de mostrar la información del empleado.
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */

import java.util.*;

public class Empleado{
  private long cuil;
  private String apellido;
  private String nombre;
  private double sueldoBasico;
  private int anioIngreso;
  
  public Empleado(long p_cuil, String p_apellido, String p_nombre, 
  double p_importe, int p_anio){
    setCuil(p_cuil);
    setApellido(p_apellido);
    setNombre(p_nombre);
    setSueldoBasico(p_importe);
    setAnioIngreso(p_anio);
  }
  
  public long getCuil(){ return cuil; }
  
  public String getApellido(){ return apellido; }
  
  public String getNombre(){ return nombre; }
  
  public double getSueldoBasico(){ return sueldoBasico; }
  
  public int getAnioIngreso(){ return anioIngreso; }
  
  private void setCuil(long p_cuil){
    cuil = p_cuil;
  }
  
  private void setApellido(String p_apellido){
    apellido = p_apellido;
  }
  
  private void setNombre(String p_nombre){
    nombre = p_nombre;
  }
  
  private void setSueldoBasico(double p_sueldoBasico){
    sueldoBasico = p_sueldoBasico;
  }
  
  private void setAnioIngreso(int p_anioIngreso){
    anioIngreso = p_anioIngreso;
  }
  
  /**
   * Calcula la antigüedad del empleado en años.
   * 
   * @return cantidad de años desde el ingreso hasta la fecha actual
   */
  public int antiguedad(){
    Calendar fechaActual = new GregorianCalendar();
    int anioActual = fechaActual.get(Calendar.YEAR);
    return anioActual - getAnioIngreso();
  }
  
  /**
   * Calcula el descuento aplicado al empleado.
   * Incluye un 20% del sueldo básico más $1500 fijos.
   * 
   * @return valor del descuento
   */
  private double descuento(){
    return getSueldoBasico()*0.2 + 1500;
  }
  
  /**
   * Calcula el adicional según la antigüedad del empleado:
   * - <2 años: 2% del sueldo básico
   * - 2-9 años: 4% del sueldo básico
   * - ≥10 años: 6% del sueldo básico
   * 
   * @return valor del adicional
   */
  private double adicional(){
    double antiguedadAux = antiguedad();
    if(antiguedadAux < 2){
      return getSueldoBasico()*1.02;
    }else if(antiguedadAux >= 2 && antiguedadAux <10){
      return getSueldoBasico()*1.04;
    }else{
      return getSueldoBasico()*1.06;
    }
  }
  
  /**
   * Calcula el sueldo neto del empleado.
   * 
   * @return sueldo básico más adicional menos descuentos
   */
  public double sueldoNeto(){
    return getSueldoBasico() + adicional() - descuento();
  }
  
  /** 
   * Devuelve el nombre completo en formato "Nombre Apellido".
   * 
   * @return String con "Nombre Apellido"
   */
  public String nomYApe(){
    return getNombre() +" "+getApellido();
  }
  
  /** 
   * Devuelve el nombre completo en formato "Apellido, Nombre".
   * 
   * @return String con "Apellido, Nombre"
   */
  public String apeYNom(){
    return getApellido() +", "+getNombre();
  }
  
  /**
   * Muestra en consola la información completa del empleado:
   * nombre, apellido, CUIL, antigüedad y sueldo neto.
   */
  public void mostrar(){
    System.out.println("Nombre y Apellido: "+nomYApe());
    System.out.println("CUIL: "+getCuil()+" Antiguedad: "+antiguedad()+" años de servicio");
    System.out.println("Sueldo Neto: $"+sueldoNeto());
  }
  
  /**
   * Devuelve la información del empleado en una sola línea.
   * 
   * @return String con CUIL, nombre y sueldo neto
   */
  public String mostrarLinea(){
    return getCuil()+" "+apeYNom()+" "+"..............."+"$"+sueldoNeto();
  }
}
/**
 * La clase Persona representa a una persona con datos básicos como
 * DNI, nombre, apellido y año de nacimiento.
 * 
 * Ofrece métodos para obtener la edad actual y mostrar la información
 * de la persona en diferentes formatos.
 * 
 * @author Gustavo Montes Palavecino 
 * @version 1.0.0
 */

import java.util.*;

public class Persona{
  private int nroDni;
  private String nombre;
  private String apellido;
  private int anioNacimiento;
    
  /**
  * Constructor de la clase Persona.
  * 
  * @param p_nroDni DNI de la persona.
  * @param p_nombre Nombre de la persona.
  * @param p_apellido Apellido de la persona.
  * @param p_anioNacimiento Año de nacimiento de la persona.
  */
  Persona(int p_nroDni, String p_nombre, String p_apellido, int p_anioNacimiento){
    setDni(p_nroDni);
    setNombre(p_nombre);
    setApellido(p_apellido);
    setAnioNacimiento(p_anioNacimiento);
  }
       
  private void setDni(int p_Dni){
    nroDni = p_Dni;
  }
   
  private void setNombre(String p_nombre){
    nombre = p_nombre;
  }
   
  private void setApellido(String p_apellido){
    apellido = p_apellido;
  }
   
  private void setAnioNacimiento(int p_anio){
    anioNacimiento = p_anio;
  }
   
  public int getDni(){return nroDni;}
  
  public String getNombre(){return nombre;}
  
  public String getApellido(){return apellido;}
  
  public int getAnioNacimienyo(){return anioNacimiento;}
   
  /**
  * Calcula la edad de la persona en base al año actual.
  * 
  * @return la edad en años.
  */
  public int edad(){
    Calendar fechaHoy = new GregorianCalendar();
    int anioActual = fechaHoy.get(Calendar.YEAR);
    int calculo = anioActual - getAnioNacimienyo();
    return calculo;
  }
  
  /**
  * Devuelve el nombre y apellido en formato "Nombre Apellido".
  * 
  * @return nombre seguido de apellido.
  */
  public String nomYApe (){
    return getNombre() + " " + getApellido(); 
  }
  
  /**
  * Devuelve el apellido y nombre en formato "Apellido Nombre".
  * 
  * @return apellido seguido de nombre.
  */
  public String apeYNom (){
    return getApellido() + " " + getNombre(); 
  }
         
  /**
  * Muestra la información completa de la persona:
  * nombre y apellido, DNI y edad.
  */
  public void mostrar () {
    System.out.println ("nombre y apellido :" + " " + nomYApe());
    System.out.println ("dni: " + " " + getDni());
    System.out.println ("edad: " + " " + edad());
  }
}
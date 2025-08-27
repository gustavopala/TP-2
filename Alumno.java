/**
 * La clase Alumno representa a un estudiante identificado por su número de LU,
 * nombre y apellido, junto con dos notas parciales.
 * 
 * Permite calcular el promedio de las notas, verificar si el alumno aprueba 
 * y mostrar toda su información en consola.
 * 
 * Un alumno aprueba si el promedio es mayor a 7.0 y ambas notas son al menos 6.0.
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class Alumno{
  private int lu;
  private String nombre;
  private String apellido;
  private double nota1;
  private double nota2;
  
  /**
   * Constructor de la clase Alumno.
   * 
   * Inicializa las notas en 0.
   * 
   * @param p_lu número de libreta universitaria (LU)
   * @param p_nombre nombre del alumno
   * @param p_apellido apellido del alumno
   */
  Alumno(int p_lu, String p_nombre, String p_apellido){
    setLu(p_lu);
    setNombre(p_nombre);
    setApellido(p_apellido);
    setNota1(0);
    setNota2(0);
  }
  
  public int getLu(){ return lu; }
  
  public String getNombre(){ return nombre; }
  
  public String getApellido(){ return apellido; }
  
  public double getNota1(){ return nota1; }
  
  public double getNota2(){ return nota2; }
 
  private void setLu(int p_lu){
    lu = p_lu;
  }
    
  private void setNombre(String p_nombre){
    nombre = p_nombre;
  }
 
  private void setApellido(String p_apellido){
    apellido = p_apellido;
  }
    
  public void setNota1(double p_nota){
    nota1 = p_nota;
  }
    
  public void setNota2(double p_nota){
    nota2 = p_nota;
  }
  
  /**
   * Indica si el alumno aprueba según las condiciones:
   * promedio mayor a 7.0 y ambas notas al menos 6.0.
   * 
   * @return true si aprueba, false si desaprueba
   */
  private boolean aprueba() {
    double promedio = promedio();
    return (promedio > 7.0) && (getNota1() >= 6.0 && getNota2() >= 6.0);
  }
  
  /**
   * Devuelve un mensaje con la leyenda "APROBADO" o "DESAPROBADO"
   * según el resultado del método {@link #aprueba()}.
   * 
   * @return "APROBADO" si cumple las condiciones, "DESAPROBADO" en caso contrario
   */
  private String leyendaAprueba(){
    if(aprueba()){
      return "APROBADO";
    }else{
      return "DESAPROBADO";
    }
  }
  
  /**
   * Calcula el promedio entre nota1 y nota2.
   * 
   * @return el promedio de las dos notas
   */
  public double promedio(){
    return (getNota1() + getNota2()) / 2.0;
  }
  
  /**
   * Devuelve el nombre completo en formato "Nombre Apellido".
   * 
   * @return String con "Nombre Apellido"
   */
  public String nomYApe(){
    return getNombre()+" "+getApellido();
  }
  
  /**
   * Devuelve el nombre completo en formato "Apellido Nombre".
   * 
   * @return String con "Apellido Nombre"
   */
  public String apeYNom(){
    return getApellido()+" "+getNombre();
  }
  
  /**
   * Muestra en consola los datos completos del alumno:
   * nombre, apellido, LU, notas, promedio y leyenda de aprobación.
   */
  public void mostrar(){
    System.out.println("Nombre y Apellido: "+nomYApe());
    System.out.println("Lu: "+getLu()+" "+"Notas :"+getNota1()+"-"+getNota2());
    System.out.println("Promedio: "+promedio()+"-"+leyendaAprueba());
  }
}
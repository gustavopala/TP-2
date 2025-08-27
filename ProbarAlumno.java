/**
 * La clase ProbarAlumno permite crear y probar objetos de la clase {@link Alumno}.
 * 
 * Crea instancias de alumnos, asigna notas, muestra su información
 * y verifica la salida de algunos métodos como {@code apeYNom()} y {@code mostrar()}.
 * 
 * @see Alumno
 * 
 * @author Gustavo Montes Palavecino
 * @version 1.0.0
 */
public class ProbarAlumno{
  public static void main(String [] args){
    Alumno alumno1 = new Alumno( 2020, "Juan", "Perez");
    Alumno alumno2 = new Alumno( 2051, "María", "Gomez");
    System.out.println("Alumno1: "+ alumno1.apeYNom());
    System.out.println("Alumno2: "+ alumno2.apeYNom());
    alumno1.setNota1(5.99);
    alumno1.setNota2(10);
    alumno2.setNota1(7.85);
    alumno2.setNota2(8.5);
    alumno1.mostrar();
    alumno2.mostrar();
  }
}
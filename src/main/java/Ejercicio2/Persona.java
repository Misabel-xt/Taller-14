package Ejercicio2;
/*1. Define una clase Persona con un método presentarse que imprima un mensaje general.
2. Define dos clases derivadas (Estudiante y Profesor) que sobrescriban presentarse para
 mostrar mensajes específicos.
3. Crea una clase de prueba donde instancies objetos de Persona, Estudiante y Profesor,
 y uses polimorfismo para invocar presentarse.
 */

public class Persona {

    public void presentarse(){
        System.out.println("Hola, soy una persona");
    }

}

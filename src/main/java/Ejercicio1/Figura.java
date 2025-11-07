package Ejercicio1;
/*1. Define una clase Figura con un método calcularArea que imprima un mensaje general.
2. Define dos clases derivadas (Circulo y Rectangulo) que sobrescriban calcularArea para mostrar sus
respectivas áreas.
 3. Crea una clase de prueba que demuestre el uso del polimorfismo al calcular las áreas de diferentes figuras.*/

public class Figura {

    public double calcularArea(){

        System.out.println("El area de la figura es: Area de la figura");
        return 0;

    }

    public void mostrarArea(){
        System.out.println("El area de la figura es: " + calcularArea());
    }

}

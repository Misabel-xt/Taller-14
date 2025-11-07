package Errores;
/*1. Intenta invocar un método que exista solo en una clase derivada utilizando una referencia de la
clase base y observa el error de compilación.
2. Crea una clase derivada que sobrescriba un método pero que no modifique realmente el comportamiento
del método de la clase base, y discute
por qué esto es una mala práctica.*/

public class ClaseBase {

    public void saludar(){
        System.out.println("Hola!");
    }

}

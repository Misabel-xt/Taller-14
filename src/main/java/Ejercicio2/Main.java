package Ejercicio2;

public class Main {
    public static void main(String[] args) {

        //Guardamos el objeto en una referencia de la clase padre
        Persona p1 = new Persona();
        Persona e2 = new Estudiante();
        Persona p3 = new Profesor();

        //En tiempo de ejecución, Java sabe que esta referencia apunta a un objeto de una clase hija específica
        p1.presentarse();
        e2.presentarse();
        p3.presentarse();

    }
}

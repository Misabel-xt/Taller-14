package Ejercicio4;

public class Main {
    public static void main(String[] args) {
        //Los objetos de las clases hijas especificas se almacenan en una referencia de la clase padre
        Vehiculo v1  = new Vehiculo();
        Vehiculo v2 = new Coche();
        Vehiculo v3  = new Bicicleta();

        v1.mover();
        v2.mover();
        v3.mover();

    }
}

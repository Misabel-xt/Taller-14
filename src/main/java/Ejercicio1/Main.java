package Ejercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Elija la opción correspondiente al tipo de figura a la cual quiera calcular su area" +
                "\n 1. circulo" +
                "\n 2. Rectangulo");

        int opcion = sc.nextInt();
        sc.nextLine();

        //Referencia de la clase padre
        Figura f1;

        switch(opcion){
            case 1:
                System.out.println("Ingrese el valor del radio del circulo");
                double radio = sc.nextDouble();

                //Objeto de la clase padre guarda a un objeto de la clase hija
                f1 = new Circulo(radio);
                f1.mostrarArea();
                break;
                case 2:
                    System.out.println("Ingrese el valor de la base del rectangulo del rectangulo: ");
                    double base = sc.nextDouble();

                    System.out.println("Ingrese el valor de la altura del rectangulo: ");
                    double altura = sc.nextDouble();

                    //Objeto de la clase padre guarda a un objeto de la clase hija
                    f1 = new Rectangulo(base, altura);
                    f1.mostrarArea();
                    break;
                    default:
                        System.out.println("No se ha elegido ninguna opción, vuelva a intentarlo");
        }
    }
}

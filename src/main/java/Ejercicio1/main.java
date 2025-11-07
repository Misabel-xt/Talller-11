package Ejercicio1;

import java.util.Scanner;

public class main {
    public static void main() {

        System.out.println("Elija la opción correspondiente al tipo de figura a la cual quiera calcular su area" +
                "\n 1. Circulo" +
                "\n 2. Rectangulo");

        Scanner teclado = new Scanner(System.in);
        int opcion = teclado.nextInt();
        teclado.nextLine();

        switch (opcion) {
            case 1:
                System.out.println("Ingrese el valor del radio del cierculo: ");
                double radio = teclado.nextDouble();

                Circulo c1 = new Circulo(radio);
                c1.mostrarArea();
                break;
                case 2:
                    System.out.println("Ingrese el valor de la base del rectangulo del rectangulo: ");
                    double base = teclado.nextDouble();

                    System.out.println("Ingrese el valor de la altura del rectangulo: ");
                    double altura = teclado.nextDouble();

                    Rectangulo r1 = new Rectangulo(base, altura);
                    r1.mostrarArea();
                    break;
            default:
                System.out.println("No se ha elegido ninguna opción, vuelva a intentarlo");
        }

        //Ejercicio 3
       // Figura f1 = new Figura();
       // f1.mostrarArea();


    }
}

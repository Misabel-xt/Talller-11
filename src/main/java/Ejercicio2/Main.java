package Ejercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese la opción correspondiente al tipo de empleado al cual vaya a calcular el salario" +
                "\n 1. Gerente" +
                "\n 2. Vendedor");

        int opcion = teclado.nextInt();
        teclado.nextLine();

        switch(opcion){
            case 1:
                System.out.println("Ingrese el nombre del gerente: ");
                String nombre = teclado.nextLine();
                System.out.println("Ingrese el salario del Gerente: ");
                int salario = teclado.nextInt();

                Gerente g1 = new Gerente(nombre,salario);
                g1.mostrarDetalles();
                break;
                case 2:
                    System.out.println("Ingrese el nombre del vendedor: ");
                    String nombreVendedor = teclado.nextLine();
                    System.out.println("Ingrese el salario base del vendedor: ");
                    int salarioVendedor = teclado.nextInt();
                    System.out.println("Ingrese la venta mensual del vendedor:");
                    int ventaMensual = teclado.nextInt();


                    Vendedor v1 = new Vendedor(nombreVendedor,salarioVendedor,ventaMensual);
                    v1.mostrarDetalles();
                    break;
        }
    }
}

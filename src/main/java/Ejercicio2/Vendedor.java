package Ejercicio2;

public class Vendedor extends Empleado {

    private int ventaMensual;
    private double bono = 0.1;

    public Vendedor(String nombre, int salarioBase, int ventaMensual) {
        super(nombre, salarioBase);
        setVentaMensual(ventaMensual);
    }

    public void setVentaMensual(int ventaMensual) {
        if (ventaMensual > 0) {
            this.ventaMensual = ventaMensual;
        }else {
            System.out.println("Las ventas mensuales del vendedor no pueden ser menores o iguales a 0");
        }
    }

    @Override
    public int calcularSalario(){
        if (ventaMensual > 2500000) {
            double salario = (ventaMensual * bono) + super.salarioBase;
            return (int) salario;
        }else {
            return super.salarioBase;
        }
    }

    @Override
    public void mostrarDetalles(){
        System.out.println("El salario del vendedor de nombre: " + super.nombre + " es :" + calcularSalario());
    }

}

package Ejercicio2;

public class Gerente extends Empleado {

    public Gerente(String nombre, int salarioBase) {
        super(nombre, salarioBase);
    }

    @Override
    public int calcularSalario() {
        return super.salarioBase;
    }

    @Override
    public void mostrarDetalles(){
        System.out.println("El salario del Gerente de nombre " + super.nombre + " es :" + calcularSalario());
    }
}

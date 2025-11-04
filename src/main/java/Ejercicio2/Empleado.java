package Ejercicio2;
/*1. Define una clase abstracta Empleado con un método abstracto calcularSalario.
2. Crea dos clases derivadas (Gerente y Vendedor) que extiendan Empleado y proporcionen
 sus propias implementaciones de calcularSalario.
3. Define un método mostrarDetalles en Empleado y utiliza calcularSalario para
 mostrar los detalles del empleado
 */

public abstract class Empleado {

    protected String nombre;
    protected int salarioBase;

    public Empleado(String nombre, int salarioBase) {
        setNombre(nombre);
        setSalarioBase(salarioBase);
    }

    public void setNombre(String nombre) {
        if(nombre != null){
            this.nombre = nombre;
        }else {
            System.out.println("Error, el nombre no puede estar vacio");
        }
    }

    public void setSalarioBase(int salarioBase) {
        if(salarioBase >= 0) {
          this.salarioBase = salarioBase;
        }else {
            System.out.println("Error, el salario base no puede ser igual ni menor a 0");
        }
    }

    public abstract int calcularSalario();

    public void mostrarDetalles(){
        System.out.println("El salario del empleado de nombre " + this.nombre + " es: " + calcularSalario());
    }
}

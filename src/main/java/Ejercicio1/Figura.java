package Ejercicio1;
/*1. Define una clase abstracta Figura con un método abstracto calcularArea.
2. Crea dos clases derivadas (Circulo y Rectangulo) que extiendan Figura y
proporcionen sus propias implementaciones de calcularArea.
 3. Define un método mostrarArea en Figura y utiliza calcularArea para
mostrar el área.*/

public abstract class Figura {

    public abstract double calcularArea();
    public void mostrarArea(){
        System.out.println("El area de la figura es igual a: " + calcularArea());
    }
}

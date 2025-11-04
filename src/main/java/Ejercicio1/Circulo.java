package Ejercicio1;

public class Circulo extends Figura {

    protected double radio;

    public Circulo(double radio){
        setRadio(radio);
    }

    public void setRadio(double radio){
        if(radio > 0){
            this.radio = radio;
        }else {
            System.out.println("Error, el radio no puede ser menor ni igual a 0");
        }
    }

    @Override
    public double calcularArea(){
        return Math.PI * radio * radio;
    }

    @Override
    public void mostrarArea(){
        System.out.println("El area del circulo es igual a: " + calcularArea());
    }
}

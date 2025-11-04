package Ejercicio1;

public class Rectangulo extends Figura {

    protected double base;
    protected double altura;

    public Rectangulo(double base, double altura){
        setBase(base);
        setAltura(altura);
    }

    public void setBase(double base){
        if(base > 0){
            this.base = base;
        }else {
            System.out.println("Error, la base no puede ser menor ni igual a 0");
        }
    }

    public void setAltura(double altura){
        if (altura > 0){
            this.altura = altura;
        }else {
            System.out.println("Error, altura no puede ser menor ni igual a 0");
        }
    }

    @Override
    public double calcularArea(){
        return base*altura;
    }

    @Override
    public void mostrarArea(){
        System.out.println("El area del rectangulo es igual a: " + calcularArea());
    }
}

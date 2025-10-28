package com.co.zyoz.figuras2d;

public class Circulo implements Figura2D{
    double radio;

    public Circulo(double radio){
        this.radio = radio;
    }


    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

}

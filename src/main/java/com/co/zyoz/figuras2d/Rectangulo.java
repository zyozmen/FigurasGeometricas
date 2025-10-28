package com.co.zyoz.figuras2d;

public class Rectangulo implements Figura2D{
    double base;
    double altura;

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        return (base * 2) + (altura * 2);
    }


}

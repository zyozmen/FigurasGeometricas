package com.co.zyoz.figuras2d;

public class Triangulo implements Figura2D{
    double base;
    double altura;
    double hipotenusa;

    public Triangulo(double base, double altura, double hipotenusa) {
        this.base = base;
        this.altura = altura;
        this.hipotenusa = hipotenusa;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return base + altura + hipotenusa;
    }
}

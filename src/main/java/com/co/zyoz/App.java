package com.co.zyoz;

import com.co.zyoz.figuras2d.Circulo;
import com.co.zyoz.figuras2d.Figura2D;
import com.co.zyoz.figuras2d.Rectangulo;
import com.co.zyoz.figuras2d.Triangulo;

import static com.co.zyoz.util.Util.*;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        menu();
    }

    private static void menu() {

        presentarEnPantalla("Seleccione una figura:");
        presentarEnPantalla("1. Circulo");
        presentarEnPantalla("2. Rectangulo");
        presentarEnPantalla("3. Triangulo");
        presentarEnPantalla("4. Salir ");
        String opcion = leerDatos();
        switch (opcion) {
            case "1":
                circuloManager();
                break;
            case "2":
                rectanguloManager();
                break;
            case "3":
                trianguloManager();
                break;
            case "4":
                presentarEnPantalla("Saliendo...");
                break;
            default:
                presentarEnPantalla("Opcion no valida");
                menu();
                break;
        }

    }

    private static void trianguloManager() {
        presentarEnPantalla("Ha seleccionado Triangulo");
        presentarEnPantalla("Digite la base del Triangulo:");
        double base = leerDobles();
        presentarEnPantalla("Digite la altura del Triangulo:");
        double altura = leerDobles();
        presentarEnPantalla("Digite la hipotenusa del Triangulo:");
        double hipotenusa = leerDobles();

        figuraMenu(new Triangulo(base, altura, hipotenusa));
    }

    private static void rectanguloManager() {
        presentarEnPantalla("Ha seleccionado Rectangulo");
        presentarEnPantalla("Digite la base del Rectangulo:");
        double base = leerDobles();
        presentarEnPantalla("Digite la altura del Rectangulo:");
        double altura = leerDobles();
        figuraMenu(new Rectangulo(base, altura));
    }

    private static void circuloManager() {
        presentarEnPantalla("Ha seleccionado Circulo");
        presentarEnPantalla("Digite el Radio del Circulo:");
        figuraMenu(new Circulo(Double.parseDouble(leerDatos())));
    }

    private static void figuraMenu(Figura2D figura2D) {
        presentarEnPantalla("1. Area");
        presentarEnPantalla("2. Perimetro");
        presentarEnPantalla("3. Salir");
        String opcion = leerDatos();
        switch (opcion) {
            case "1":
                presentarEnPantalla("Ha seleccionado Area");
                presentarEnPantalla(" El area es: "+ figura2D.calcularArea());
                figuraMenu(figura2D);
                break;
            case "2":
                presentarEnPantalla("Ha seleccionado Perimetro");
                presentarEnPantalla(" El perimetro es: "+ figura2D.calcularPerimetro());
                figuraMenu(figura2D);
                break;
            case "3":

                presentarEnPantalla("Saliendo...");
                menu();
                break;
            default:
                presentarEnPantalla("Opcion no valida");
                figuraMenu(figura2D);
                break;
        }
    }
}

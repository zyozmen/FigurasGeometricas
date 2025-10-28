package com.co.zyoz.util;

import java.io.Console;
import java.util.Scanner;

public class Util {

    public static String leerDatos() {
        Console console = System.console();
        if (console != null) {
            return console.readLine();
        } else {
            Scanner scanner = new Scanner(System.in);
            try {
                return scanner.nextLine();
            } catch (java.util.NoSuchElementException e) {
                return "";
            }
        }

    }
    public static double leerDobles(){
        try {
            return Double.parseDouble(leerDatos());
        } catch (NumberFormatException e) {
            presentarEnPantalla("Valor equivocado, por favor ingrese un número válido:");
            return leerDobles();
        }
    }

    public static void presentarEnPantalla(String mensaje) {
        System.out.println(mensaje);
    }
}

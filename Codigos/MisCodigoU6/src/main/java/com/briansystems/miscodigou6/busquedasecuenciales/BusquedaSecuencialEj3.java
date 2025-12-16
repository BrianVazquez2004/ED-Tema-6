package com.briansystems.miscodigou6.busquedasecuenciales;

public class BusquedaSecuencialEj3 {

    public static int contarComparaciones(int[] datos, int valor) {
        int comparaciones = 0;
        for (int dato : datos) {
            comparaciones++;
            if (dato == valor) break;
        }
        return comparaciones;
    }
}

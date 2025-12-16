package com.briansystems.miscodigou6.busquedasecuenciales;

public class BusquedaSecuencialEj1 {

    public static int buscar(int[] datos, int valor) {
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == valor) {
                return i;
            }
        }
        return -1;
    }
}

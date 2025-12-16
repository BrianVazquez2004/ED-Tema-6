package com.briansystems.miscodigou6.busquedasecuenciales;

public class BusquedaSecuencialEj4 {

    public static boolean buscar(int[] datos, int valor) {
        for (int i = datos.length - 1; i >= 0; i--) {
            if (datos[i] == valor) {
                return true;
            }
        }
        return false;
    }
}

package com.briansystems.miscodigou6.busquedasbinarias;

import java.util.Arrays;

public class BusquedaBinariaEj2 {

    public static int buscar(int[] datos, int valor) {
        Arrays.sort(datos);
        return BusquedaBinariaEj1.buscar(datos, valor);
    }
}

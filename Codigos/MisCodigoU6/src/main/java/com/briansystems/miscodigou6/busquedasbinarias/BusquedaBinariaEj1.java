package com.briansystems.miscodigou6.busquedasbinarias;

public class BusquedaBinariaEj1 {

    public static int buscar(int[] datos, int valor) {
        int inicio = 0, fin = datos.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            if (datos[medio] == valor) return medio;
            if (datos[medio] < valor) inicio = medio + 1;
            else fin = medio - 1;
        }
        return -1;
    }
}

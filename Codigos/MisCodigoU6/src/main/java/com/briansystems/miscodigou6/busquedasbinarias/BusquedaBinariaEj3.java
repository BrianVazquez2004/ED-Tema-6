package com.briansystems.miscodigou6.busquedasbinarias;

public class BusquedaBinariaEj3 {

    public static String pasosBusqueda(int[] datos, int valor) {
        int inicio = 0, fin = datos.length - 1;
        String pasos = "";

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            pasos += datos[medio] + " ";
            if (datos[medio] == valor) break;
            if (datos[medio] < valor) inicio = medio + 1;
            else fin = medio - 1;
        }
        return pasos;
    }
}

package com.briansystems.miscodigou6.busquedasecuenciales;

public class BusquedaSecuencialEj2 {

    public static boolean buscar(String[] nombres, String buscado) {
        for (String nombre : nombres) {
            if (nombre.equalsIgnoreCase(buscado)) {
                return true;
            }
        }
        return false;
    }
}

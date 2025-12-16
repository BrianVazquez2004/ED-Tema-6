package com.briansystems.miscodigou6.busquedashash;

import java.util.HashMap;

public class BusquedaHashEj3 {

    private HashMap<Integer, String> datos = new HashMap<>();

    public boolean insertarSiNoExiste(int clave, String valor) {
        if (!datos.containsKey(clave)) {
            datos.put(clave, valor);
            return true;
        }
        return false;
    }
}

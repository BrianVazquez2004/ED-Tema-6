package com.briansystems.miscodigou6.busquedashash;

import java.util.HashMap;

public class BusquedaHashEj1 {

    private HashMap<Integer, String> tabla = new HashMap<>();

    public void insertar(int clave, String valor) {
        tabla.put(clave, valor);
    }

    public String buscar(int clave) {
        return tabla.get(clave);
    }
}

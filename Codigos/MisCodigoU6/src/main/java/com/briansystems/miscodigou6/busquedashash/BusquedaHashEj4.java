package com.briansystems.miscodigou6.busquedashash;

import java.util.HashMap;

public class BusquedaHashEj4 {

    private HashMap<Integer, String> datos = new HashMap<>();

    public void eliminar(int clave) {
        datos.remove(clave);
    }

    public boolean existe(int clave) {
        return datos.containsKey(clave);
    }
}

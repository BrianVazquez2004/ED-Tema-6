package com.briansystems.miscodigou6.busquedashash;

import java.util.HashMap;

public class BusquedaHashEj2 {

    private HashMap<String, String> alumnos = new HashMap<>();

    public void agregar(String codigo, String nombre) {
        alumnos.put(codigo, nombre);
    }

    public boolean existe(String codigo) {
        return alumnos.containsKey(codigo);
    }
}

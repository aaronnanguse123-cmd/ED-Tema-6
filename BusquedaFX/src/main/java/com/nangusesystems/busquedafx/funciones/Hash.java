package com.nangusesystems.busquedafx.funciones;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Hash {

    private final int tam;
    private final List<List<Integer>> tabla = new ArrayList<>();

    public Hash(int tam) {
        this.tam = tam;
        for (int i = 0; i < tam; i++) {
            tabla.add(new LinkedList<>());
        }
    }

    // Función hash: residuo de la división
    public int funcion(int clave) {
        return Math.floorMod(clave, tam);
    }

    public void insertar(int clave) {
        tabla.get(funcion(clave)).add(clave);
    }

    // Devuelve {índice en la tabla, posición en la cubeta, comparaciones}.
    // Posición -1 si no lo encuentra.
    public int[] buscar(int clave) {
        int indice = funcion(clave);
        List<Integer> cubeta = tabla.get(indice);
        int comparaciones = 0;
        for (int i = 0; i < cubeta.size(); i++) {
            comparaciones++;
            if (cubeta.get(i) == clave) {
                return new int[]{indice, i, comparaciones};
            }
        }
        return new int[]{indice, -1, comparaciones};
    }

    // Muestra la tabla completa
    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tam; i++) {
            sb.append("[").append(i).append("] -> ").append(tabla.get(i)).append("\n");
        }
        return sb.toString();
    }
}
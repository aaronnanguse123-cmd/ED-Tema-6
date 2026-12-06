package com.nangusesystems.busquedafx.funciones;

public class Secuencial {

    // Devuelve {posición, comparaciones}. Posición -1 si no lo encuentra.
    public int[] buscar(int[] arreglo, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arreglo.length; i++) {
            comparaciones++;
            if (arreglo[i] == valor) {
                return new int[]{i, comparaciones};
            }
        }
        return new int[]{-1, comparaciones};
    }
}
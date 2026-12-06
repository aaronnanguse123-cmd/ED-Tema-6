package com.nangusesystems.busquedafx.funciones;

public class Binaria {

    // El arreglo DEBE estar ordenado.
    // Devuelve {posición, comparaciones}. Posición -1 si no lo encuentra.
    public int[] buscar(int[] ordenado, int valor) {
        int bajo = 0;
        int alto = ordenado.length - 1;
        int comparaciones = 0;

        while (bajo <= alto) {
            int medio = (bajo + alto) / 2;
            comparaciones++;
            if (ordenado[medio] == valor) {
                return new int[]{medio, comparaciones};
            } else if (ordenado[medio] < valor) {
                bajo = medio + 1;      // descarta la mitad izquierda
            } else {
                alto = medio - 1;      // descarta la mitad derecha
            }
        }
        return new int[]{-1, comparaciones};
    }
}
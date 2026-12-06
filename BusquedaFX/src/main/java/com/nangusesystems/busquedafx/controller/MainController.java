package com.nangusesystems.busquedafx.controller;

import com.nangusesystems.busquedafx.funciones.Binaria;
import com.nangusesystems.busquedafx.funciones.Hash;
import com.nangusesystems.busquedafx.funciones.Secuencial;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;

public class MainController {

    @FXML private TextField txtNumeros;
    @FXML private TextField txtBuscar;
    @FXML private TextArea txtResultado;

    // ============ MENÚ PRINCIPAL ============
    @FXML
    private void onBtnSecuencial(ActionEvent event) {
        abrirVentana(event, "secuencial-view.fxml", "Búsqueda Secuencial");
    }

    @FXML
    private void onBtnBinaria(ActionEvent event) {
        abrirVentana(event, "binaria-view.fxml", "Búsqueda Binaria");
    }

    @FXML
    private void onBtnHash(ActionEvent event) {
        abrirVentana(event, "hash-view.fxml", "Búsqueda por Hash");
    }

    @FXML
    private void onVolver(ActionEvent event) {
        abrirVentana(event, "main-view.fxml", "Métodos de Búsqueda");
    }

    // ============ ALGORITMOS ============
    @FXML
    private void onBuscarSecuencial() {
        try {
            int[] arreglo = leerArreglo(txtNumeros.getText());
            int valor = Integer.parseInt(txtBuscar.getText().trim());

            int[] r = new Secuencial().buscar(arreglo, valor);

            txtResultado.setText("Lista: " + Arrays.toString(arreglo)
                    + "\nBuscando: " + valor
                    + "\n" + (r[0] >= 0 ? "Encontrado en la posición " + r[0] : "No se encontró")
                    + "\nComparaciones: " + r[1]);
        } catch (NumberFormatException e) {
            txtResultado.setText("Error: escribe solo números (lista separada por comas).");
        }
    }

    @FXML
    private void onBuscarBinaria() {
        try {
            int[] arreglo = leerArreglo(txtNumeros.getText());
            int valor = Integer.parseInt(txtBuscar.getText().trim());

            // La búsqueda binaria necesita la lista ordenada
            Arrays.sort(arreglo);

            int[] r = new Binaria().buscar(arreglo, valor);

            txtResultado.setText("Lista ordenada: " + Arrays.toString(arreglo)
                    + "\nBuscando: " + valor
                    + "\n" + (r[0] >= 0 ? "Encontrado en la posición " + r[0] : "No se encontró")
                    + "\nComparaciones: " + r[1]);
        } catch (NumberFormatException e) {
            txtResultado.setText("Error: escribe solo números (lista separada por comas).");
        }
    }

    @FXML
    private void onBuscarHash() {
        try {
            int[] claves = leerArreglo(txtNumeros.getText());
            int valor = Integer.parseInt(txtBuscar.getText().trim());

            Hash hash = new Hash(11);
            for (int c : claves) {
                hash.insertar(c);
            }

            int[] r = hash.buscar(valor);

            txtResultado.setText("Tabla hash (tamaño 11, h(k) = k mod 11):\n"
                    + hash.mostrar()
                    + "\nBuscando: " + valor + " -> cubeta " + r[0]
                    + "\n" + (r[1] >= 0 ? "Encontrado (posición " + r[1] + " en la cubeta)" : "No se encontró")
                    + "\nComparaciones: " + r[2]);
        } catch (NumberFormatException e) {
            txtResultado.setText("Error: escribe solo números (claves separadas por comas).");
        }
    }

    // ============ UTILIDADES ============
    private int[] leerArreglo(String texto) {
        String[] partes = texto.split(",");
        int[] arreglo = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            arreglo[i] = Integer.parseInt(partes[i].trim());
        }
        return arreglo;
    }

    private void abrirVentana(ActionEvent event, String archivoFxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/nangusesystems/busquedafx/" + archivoFxml));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(new Scene(loader.load(), 800, 500));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.controller;

import ucr.ac.cr.quierosermusico.model.*;
import ucr.ac.cr.quierosermusico.view.*;

import javax.swing.*;

/**
 *
 * @author Usuario
 */
public class ControladorEvaluacion {

    private final Evaluacion evaluacion = Evaluacion.crearEvaluacionInicial();
    private final Runnable volverMenu;
    private VentanaEvaluacion ventana;

    public ControladorEvaluacion(Runnable volverMenu) {
        this.volverMenu = volverMenu;
    }

    public void iniciar() {
        ventana = new VentanaEvaluacion(evaluacion, this::responder, this::siguiente, this::cancelar);
        ventana.setVisible(true);
    }

    public void responder(int opcion) {
        evaluacion.responder(opcion);
    }

    public void siguiente() {
        if (evaluacion.getIndiceActual() + 1 < evaluacion.getTotalPreguntas()) {
            evaluacion.siguientePregunta();
            ventana.mostrarPregunta(evaluacion);
        } else {
            mostrarResultados();
        }
    }

    public void mostrarResultados() {
        ventana.dispose();
        VentanaResultados resultados = new VentanaResultados(evaluacion, () -> {
            resultadosCerrar();
            volverMenu.run();
        });
        resultados.setVisible(true);
    }

    private void resultadosCerrar() {
    }

    private void cancelar() {
        ventana.dispose();
        volverMenu.run();
    }

}

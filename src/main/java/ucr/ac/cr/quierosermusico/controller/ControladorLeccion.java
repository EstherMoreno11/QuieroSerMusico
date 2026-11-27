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
public class ControladorLeccion {

    private final Libro libro = Libro.crearLibroInicial();
    private final Metronomo metronomo = new Metronomo(60);
    private final Runnable volverMenu;
    private VentanaLeccion ventana;

    public ControladorLeccion(Runnable volverMenu) {
        this.volverMenu = volverMenu;
    }

    public void iniciar() {
        ventana = new VentanaLeccion(libro, this::paginaAnterior, this::paginaSiguiente,
                this::cerrar, this::iniciarMetr, this::detenerMetr, this::reproducirNota, metronomo::setBpm, this::alternarMetr);
        ventana.setVisible(true);
    }

    public void paginaSiguiente() {
        if (libro.haySiguiente()) {
            libro.siguiente();
        } else {
            cerrar();
            return;
        }
        ventana.mostrarPagina(libro);
    }

    public void paginaAnterior() {
        if (libro.anterior()) {
            ventana.mostrarPagina(libro);
        }
    }

    public void reproducirNota(int indice) {
        Pagina p = libro.paginaActual();
        if (p instanceof PaginaSonido ps) {
            try {
                ps.getNotas()[indice].reproducir();
            } catch (AudioNoDisponibleException e) {
                JOptionPane.showMessageDialog(ventana, e.getMessage());
            }
        }
    }

    public void iniciarMetr() {
        try {
            metronomo.reproducir();
        } catch (AudioNoDisponibleException e) {
            JOptionPane.showMessageDialog(ventana, e.getMessage());
        }
    }

    public void detenerMetr() {
        metronomo.detener();
    }

    public void alternarMetr() {
        if (metronomo.isActivo()) {
            detenerMetr();
        } else {
            iniciarMetr();
        }
    }

    private void cerrar() {
        metronomo.detener();
        ventana.dispose();
        volverMenu.run();
    }

}
